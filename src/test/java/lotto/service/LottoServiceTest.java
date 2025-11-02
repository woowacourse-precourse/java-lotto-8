package lotto.service;

import static lotto.domain.Rank.FIVE;
import static lotto.domain.Rank.FIVE_BONUS;
import static lotto.domain.Rank.FOUR;
import static lotto.domain.Rank.SIX;
import static lotto.domain.Rank.THREE;
import static lotto.domain.Rank.ZERO;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;

import java.util.List;
import java.util.Map;
import lotto.common.util.RandomNumbersGenerator;
import lotto.common.util.RandomNumbersGeneratorImpl;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.Result;
import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class LottoServiceTest {

    private LottoService lottoService;

    @BeforeEach
    void setup() {
        RandomNumbersGenerator randomNumbersGenerator = new RandomNumbersGeneratorImpl();
        lottoService = new LottoService(randomNumbersGenerator);
    }

    @Nested
    class 기능_테스트 {

        @Test
        void 금액만큼_로또를_구매한다() {
            List<Lotto> lottos = lottoService.buy(8000);

            assertThat(lottos).hasSize(8);
        }

        @Test
        void 등수별_개수와_총_상금을_정상적으로_계산한다() {
            List<Lotto> lottos = List.of(
                    new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 8)),
                    new Lotto(List.of(1, 2, 3, 4, 9, 10))
            );

            WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

            Result result = lottoService.evaluate(lottos, winningNumbers);

            Map<Rank, Integer> counts = result.counts();
            assertAll(
                    () -> assertThat(counts.getOrDefault(SIX, 0)).isEqualTo(1),
                    () -> assertThat(counts.getOrDefault(FIVE_BONUS, 0)).isEqualTo(1),
                    () -> assertThat(counts.getOrDefault(FIVE, 0)).isEqualTo(1),
                    () -> assertThat(counts.getOrDefault(FOUR, 0)).isEqualTo(1),
                    () -> assertThat(counts.getOrDefault(THREE, 0)).isEqualTo(0),
                    () -> assertThat(counts.getOrDefault(ZERO, 0)).isEqualTo(0)
            );
            assertThat(lottoService.profitPercent(result, 2031550000)).isEqualTo("100.0%");
        }

        @Test
        void 수익률_문자열을_정상적으로_반환한다() {
            Result result = new Result(Map.of(SIX, 1), 2031550000);

            String profit = lottoService.profitPercent(result, 2031550000);

            assertThat(profit).isEqualTo("100.0%");
        }
    }

    @Nested
    class 예외_테스트 {

        @Test
        void 구매_금액이_0원이라면_예외가_발생한다() {
            assertThatThrownBy(() -> lottoService.buy(0))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void 구매_금액이_음수라면_예외가_발생한다() {
            assertThatThrownBy(() -> lottoService.buy(-1000))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void 구매_금액이_1000원_단위가_아니라면_예외가_발생한다() {
            assertThatThrownBy(() -> lottoService.buy(1500))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}
