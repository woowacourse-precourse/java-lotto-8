package lotto.service;

import static lotto.exception.LottoErrorMessage.DUPLICATED_LOTTO_NUMBER;
import static lotto.exception.LottoErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lotto.model.Lotto;
import lotto.model.LottoRank;
import org.junit.jupiter.api.Test;

class LottoWinServiceTest {

    @Test
    void 당첨_내역을_등수별로_집계한다() {
        // given
        LottoWinService lottoWinService = new LottoWinService();
        int bonusNumber = 10;

        Set<Integer> winningNumbers = new HashSet<>(List.of(1, 2, 3, 4, 5, 6));

        Set<Lotto> lottos = Set.of(
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 10))), // 2등
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 44, 45))), // 4등
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 44, 45))), // 4등
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 43, 44, 45))) // 5등
        );

        // when
        Map<LottoRank, Integer> getRanks =
                lottoWinService.getWinningResult(bonusNumber, winningNumbers, lottos);

        // then
        assertThat(getRanks).isEqualTo(Map.of(
                LottoRank.SECOND_PLACE, 1,
                LottoRank.FOURTH_PLACE, 2,
                LottoRank.FIFTH_PLACE, 1
        ));
    }

    @Test
    void 당첨_되지_않은_경우_NO_PRIZE만_존재한다() {
        // given
        LottoWinService lottoWinService = new LottoWinService();
        int bonusNumber = 10;

        Set<Integer> winningNumbers = new HashSet<>(List.of(1, 2, 3, 4, 5, 6));

        Set<Lotto> lottos = Set.of(
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16))),
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16)))
        );

        // when
        Map<LottoRank, Integer> getRanks =
                lottoWinService.getWinningResult(bonusNumber, winningNumbers, lottos);

        // then
        assertThat(getRanks).isEqualTo(Map.of(LottoRank.NO_PRIZE, 2));
    }

    @Test
    void 보너스_숫자의_범위가_유효하지_않다() {
        // given
        LottoWinService lottoWinService = new LottoWinService();
        int bonusNumber = 0;

        Set<Integer> winningNumbers = new HashSet<>(List.of(1, 2, 3, 4, 5, 6));

        Set<Lotto> lottos = Set.of(
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16))),
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16)))
        );

        // when & then
        assertThatThrownBy(() -> lottoWinService.getWinningResult(bonusNumber, winningNumbers, lottos))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(LOTTO_NUMBER_OUT_OF_RANGE.getMessage());
    }

    @Test
    void 당첨_숫자의_범위가_유효하지_않다() {
        // given
        LottoWinService lottoWinService = new LottoWinService();
        int bonusNumber = 1;

        Set<Integer> winningNumbers = new HashSet<>(List.of(-1, 2, 3, 4, 5, 46));

        Set<Lotto> lottos = Set.of(
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16))),
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16)))
        );

        // when & then
        assertThatThrownBy(() -> lottoWinService.getWinningResult(bonusNumber, winningNumbers, lottos))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(LOTTO_NUMBER_OUT_OF_RANGE.getMessage());
    }

    @Test
    void 보너스_숫자가_당첨_숫자와_중복된다() {
        // given
        LottoWinService lottoWinService = new LottoWinService();
        int bonusNumber = 1;

        Set<Integer> winningNumbers = new HashSet<>(List.of(1, 2, 3, 4, 5, 6));

        Set<Lotto> lottos = Set.of(
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16))),
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16)))
        );

        // when & then
        assertThatThrownBy(() -> lottoWinService.getWinningResult(bonusNumber, winningNumbers, lottos))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(DUPLICATED_LOTTO_NUMBER.getMessage());
    }

    @Test
    void 당첨_숫자들이_중복된다() {
        // given
        LottoWinService lottoWinService = new LottoWinService();
        int bonusNumber = 10;

        Set<Integer> winningNumbers = new HashSet<>(List.of(1, 1, 2, 2, 3, 3));

        Set<Lotto> lottos = Set.of(
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16))),
                new Lotto(new ArrayList<>(List.of(11, 12, 13, 14, 15, 16)))
        );

        // when & then
        assertThatThrownBy(() -> lottoWinService.getWinningResult(bonusNumber, winningNumbers, lottos))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(DUPLICATED_LOTTO_NUMBER.getMessage());
    }

    @Test
    void 당첨_내역에_따라_수익률을_계산한다() {
        // given
        LottoWinService lottoWinService = new LottoWinService();
        int money = 14000;
        Map<LottoRank, Integer> winningResult = Map.of(
                LottoRank.SECOND_PLACE, 1,
                LottoRank.FIFTH_PLACE, 1
        );

        // when
        BigDecimal rateOfReturn =
                lottoWinService.rateOfReturn(money, winningResult);

        // then
        assertThat(rateOfReturn).isEqualByComparingTo("214321.4285714285714285714285714286");
    }

    @Test
    void 당첨_내역이_존재하지_않는다() {
        LottoWinService lottoWinService = new LottoWinService();
        int money = 14000;
        Map<LottoRank, Integer> winningResult = Map.of();

        // when
        BigDecimal rateOfReturn =
                lottoWinService.rateOfReturn(money, winningResult);

        // then
        assertThat(rateOfReturn).isEqualByComparingTo(BigDecimal.ZERO);
    }

    @Test
    void 엄청_큰_금액에_당첨된다() {
        LottoWinService lottoWinService = new LottoWinService();
        int money = 2000000000; // 2000000장 구입
        Map<LottoRank, Integer> winningResult = Map.of(
                LottoRank.FIRST_PLACE, 2000000 // 2000000장 모두 1등 당첨
        );

        // when
        BigDecimal rateOfReturn =
                lottoWinService.rateOfReturn(money, winningResult);

        // then
        assertThat(rateOfReturn).isEqualByComparingTo("200000000");
    }
}
