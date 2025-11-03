package lotto.winningCalculator;

import lotto.domain.bounsball.BonusBall;
import lotto.domain.lotto.Lotto;
import lotto.domain.rank.LottoRank;
import lotto.domain.ticket.LottoTicket;
import lotto.domain.winning.WinningLotto;
import lotto.domain.winning.WinningLottoCalculator;
import lotto.dto.LottoInfo;
import lotto.dto.LottoResultInfo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WinningLottoCalculatorTest {

    private final WinningLottoCalculator calculator = new WinningLottoCalculator();

    @Test
    @DisplayName("사용자 로또가 당첨 번호와 3개 일치하면 5등으로 분류된다")
    void matchLottoRank_Fifth() {
        Lotto winning = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        BonusBall bonusBall = new BonusBall(7);
        WinningLotto winningLotto = new WinningLotto(winning, bonusBall);

        LottoInfo userLotto = new LottoInfo(List.of(1, 2, 3, 10, 20, 30));
        List<LottoInfo> userLottos = List.of(userLotto);

        EnumMap<LottoRank, Integer> result = calculator.matchLottoRank(userLottos, winningLotto);

        assertThat(result.get(LottoRank.FIFTH)).isEqualTo(1);
        assertThat(result.values().stream().mapToInt(i -> i).sum()).isEqualTo(1);
    }

    @Test
    @DisplayName("6개 일치하면 1등으로 분류된다")
    void matchLottoRank_First() {
        Lotto winning = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        BonusBall bonusBall = new BonusBall(7);
        WinningLotto winningLotto = new WinningLotto(winning, bonusBall);

        LottoInfo userLotto = new LottoInfo(List.of(1, 2, 3, 4, 5, 6));
        EnumMap<LottoRank, Integer> result = calculator.matchLottoRank(List.of(userLotto), winningLotto);

        assertThat(result.get(LottoRank.FIRST)).isEqualTo(1);
    }

    @Test
    @DisplayName("5개 + 보너스 번호 일치 시 2등으로 분류된다")
    void matchLottoRank_Second() {
        Lotto winning = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        BonusBall bonusBall = new BonusBall(7);
        WinningLotto winningLotto = new WinningLotto(winning, bonusBall);

        LottoInfo userLotto = new LottoInfo(List.of(1, 2, 3, 4, 5, 7));
        EnumMap<LottoRank, Integer> result = calculator.matchLottoRank(List.of(userLotto), winningLotto);

        assertThat(result.get(LottoRank.SECOND)).isEqualTo(1);
    }

    @Test
    @DisplayName("5개만 일치하면 3등으로 분류된다")
    void matchLottoRank_Third() {
        Lotto winning = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        BonusBall bonusBall = new BonusBall(7);
        WinningLotto winningLotto = new WinningLotto(winning, bonusBall);

        LottoInfo userLotto = new LottoInfo(List.of(1, 2, 3, 4, 5, 8));
        EnumMap<LottoRank, Integer> result = calculator.matchLottoRank(List.of(userLotto), winningLotto);

        assertThat(result.get(LottoRank.THIRD)).isEqualTo(1);
    }

    @Test
    @DisplayName("matchLottoRank 결과를 LottoResultInfo 리스트로 변환할 수 있다 (NONE 제외)")
    void organizeLottoResult_Valid() {
        EnumMap<LottoRank, Integer> rankMap = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            rankMap.put(rank, 1);
        }

        List<LottoResultInfo> results = calculator.organizeLottoResult(rankMap);

        assertThat(results).allMatch(info -> info.matchCount() >= 3);
        assertThat(results).noneMatch(info -> info.matchCount() == 0);
    }

    @Test
    @DisplayName("수익률 계산이 정확히 수행된다 (1등 1개, 8000원 구입 시)")
    void calculateReturns_Valid() {
        LottoResultInfo result = new LottoResultInfo(
                6, 1, false, 2_000_000_000, 2_000_000_000L
        );
        List<LottoResultInfo> results = List.of(result);
        LottoTicket ticket = new LottoTicket(8000);

        BigDecimal returns = calculator.calculateReturns(results, ticket);

        // (2,000,000,000 / 8,000) * 100 = 25,000,000.0%
        assertThat(returns).isEqualByComparingTo(BigDecimal.valueOf(25_000_000.0));
    }

    @Test
    @DisplayName("당첨이 하나도 없을 경우 수익률은 0.0%이다")
    void calculateReturns_Zero() {
        List<LottoResultInfo> results = List.of();
        LottoTicket ticket = new LottoTicket(1000);

        BigDecimal returns = calculator.calculateReturns(results, ticket);

        assertThat(returns).isEqualByComparingTo(BigDecimal.ZERO.setScale(1));
    }
}
