package lotto.domain;

import static lotto.domain.LottoResultCalculator.FIVE_BONUS_MATCH;
import static lotto.domain.LottoResultCalculator.FIVE_MATCH;
import static lotto.domain.LottoResultCalculator.FOUR_MATCH;
import static lotto.domain.LottoResultCalculator.SIX_MATCH;
import static lotto.domain.LottoResultCalculator.THREE_MATCH;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class LottoResultCalculatorTest {

    @Nested
    @DisplayName("로또 결과 계산 시 ")
    class calculateLottoResultTest {

        List<Integer> numbers;
        WinningNumbers winningNumbers;
        BonusNumber bonusNumber;
        LottoResultCalculator lottoResultCalculator;

        @BeforeEach
        void setUp() {

            numbers = List.of(1, 2, 3, 4, 5, 6);
            winningNumbers = WinningNumbers.from(numbers);
            bonusNumber = BonusNumber.of(7);
            lottoResultCalculator = new LottoResultCalculator();
        }

        @Test
        @DisplayName("3개의 번호가 일치하면 5,000원의 당첨금이 주어진다.")
        void three_match_test() {

            // given
            List<Integer> match3Numbers = List.of(1, 2, 3, 11, 12, 13);
            Lotto lotto = Lotto.of(match3Numbers);

            List<Lotto> values = List.of(lotto);
            Lottos lottos = Lottos.from(values);

            // when
            LottoResult lottoResult = lottoResultCalculator.calculate(lottos, winningNumbers, bonusNumber);

            // then
            assertThat(lottoResult.getResult(THREE_MATCH)).isEqualTo(1);
        }

        @Test
        @DisplayName("4개의 번호가 일치하면 50,000원의 당첨금이 주어진다.")
        void four_match_test() {

            // given
            List<Integer> match4Numbers = List.of(1, 2, 3, 4, 12, 13);
            Lotto lotto = Lotto.of(match4Numbers);

            List<Lotto> values = List.of(lotto);
            Lottos lottos = Lottos.from(values);

            // when
            LottoResult lottoResult = lottoResultCalculator.calculate(lottos, winningNumbers, bonusNumber);

            // then
            assertThat(lottoResult.getResult(FOUR_MATCH)).isEqualTo(1);
        }


        @Test
        @DisplayName("5개의 번호가 일치하고 보너스 번호가 일치하지 않으면 1,500,000원의 당첨금이 주어진다.")
        void five_match_not_bonus_test() {

            // given
            List<Integer> match5NoBonusNumbers = List.of(1, 2, 3, 4, 5, 8);
            Lotto lotto = Lotto.of(match5NoBonusNumbers);

            List<Lotto> values = List.of(lotto);
            Lottos lottos = Lottos.from(values);

            // when
            LottoResult lottoResult = lottoResultCalculator.calculate(lottos, winningNumbers, bonusNumber);

            // then
            assertThat(lottoResult.getResult(FIVE_MATCH)).isEqualTo(1);
        }


        @Test
        @DisplayName("5개의 번호와 보너스 번호가 일치하면 30,000,000원의 당첨금이 주어진다.")
        void five_match_bonus_test() {

            // given
            List<Integer> match5BonusNumbers = List.of(1, 2, 3, 4, 5, 7);
            Lotto lotto = Lotto.of(match5BonusNumbers);

            List<Lotto> values = List.of(lotto);
            Lottos lottos = Lottos.from(values);

            // when
            LottoResult lottoResult = lottoResultCalculator.calculate(lottos, winningNumbers, bonusNumber);

            // then
            assertThat(lottoResult.getResult(FIVE_BONUS_MATCH)).isEqualTo(1);
        }


        @Test
        @DisplayName("6개의 번호가 일치하면 2,000,000,000의 당첨금이 주어진다.")
        void six_match_test() {

            // given
            List<Integer> match6Numbers = List.of(1, 2, 3, 4, 5, 6);
            Lotto lotto = Lotto.of(match6Numbers);

            List<Lotto> values = List.of(lotto);
            Lottos lottos = Lottos.from(values);

            // when
            LottoResult lottoResult = lottoResultCalculator.calculate(lottos, winningNumbers, bonusNumber);

            // then
            assertThat(lottoResult.getResult(SIX_MATCH)).isEqualTo(1);
        }

        @Test
        @DisplayName("로또구입 금액과 로또 당첨금을 통해 소수 둘째 자리에서 반올림한 수익률이 계산 된다")
        void winning_rate_test() {

            // given
            List<Lotto> lottoValues = List.of(
                    Lotto.of(List.of(8, 21, 23, 41, 42, 43)),
                    Lotto.of(List.of(3, 5, 11, 16, 32, 38)),
                    Lotto.of(List.of(7, 11, 16, 35, 36, 44)),
                    Lotto.of(List.of(1, 8, 11, 31, 41, 42)),
                    Lotto.of(List.of(13, 14, 16, 38, 42, 45)),
                    Lotto.of(List.of(7, 11, 30, 40, 42, 43)),
                    Lotto.of(List.of(2, 13, 22, 32, 38, 45)),
                    Lotto.of(List.of(1, 3, 5, 14, 22, 45))
            );

            Lottos lottos = Lottos.from(lottoValues);

            // when
            LottoResult lottoResult = lottoResultCalculator.calculate(lottos, winningNumbers, bonusNumber);

            // then
            assertThat(lottoResult.getWinningRate()).isEqualTo(62.5);
        }
    }

}