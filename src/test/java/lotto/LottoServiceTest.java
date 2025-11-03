package lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.Money;
import lotto.domain.WinningNumber;
import lotto.service.LottoService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoServiceTest {
    private final LottoService lottoService = new LottoService();

    @Test
    @DisplayName("구입 금액에 해당하는 로또 개수가 생성된다.")
    void 구입_금액에_해당하는_로또_개수가_생성된다() {
        List<Lotto> lottos = lottoService.buyLotto(new Money(5000));

        assertThat(lottos).hasSize(5);
    }

    @Test
    @DisplayName("당첨 결과가 정상적으로 집계된다.")
    void 당첨_결과_정상적으로_집계된다() {
        WinningNumber winningNumber = new WinningNumber(Set.of(1, 2, 3, 4, 5, 6), 7);

        List<Lotto> lottos = List.of(
            new Lotto(List.of(1, 2, 3, 4, 5, 6)),
            new Lotto(List.of(1, 2, 3, 4, 5, 7)),
            new Lotto(List.of(1, 2, 3, 4, 5, 8)),
            new Lotto(List.of(1, 2, 3, 4, 9, 10)),
            new Lotto(List.of(1, 2, 3, 10, 11, 12)),
            new Lotto(List.of(1, 2, 11, 12, 13, 14))
        );

        Map<LottoRank, Integer> result = lottoService.winnerConfirm(lottos, winningNumber);

        assertThat(result.get(LottoRank.FIRST_RANK)).isEqualTo(1);
        assertThat(result.get(LottoRank.SECOND_RANK)).isEqualTo(1);
        assertThat(result.get(LottoRank.THIRD_RANK)).isEqualTo(1);
        assertThat(result.get(LottoRank.FOURTH_RANK)).isEqualTo(1);
        assertThat(result.get(LottoRank.FIFTH_RANK)).isEqualTo(1);
        assertThat(result.containsKey(LottoRank.NOTHING)).isFalse();
    }

    @Test
    @DisplayName("수익률을 계산한다.")
    void 수익률을_계산한다() {
        Map<LottoRank, Integer> result = new EnumMap<>(LottoRank.class);

        result.put(LottoRank.FIFTH_RANK, 1);
        String yield = lottoService.calculateYield(result, new Money(8000));

        assertThat(yield).isEqualTo("62.5%");
    }
}
