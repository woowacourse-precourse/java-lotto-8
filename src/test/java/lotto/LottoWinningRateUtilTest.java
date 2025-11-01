package lotto;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoWinningRateUtilTest {

    @Nested
    class 로또_번호_매칭_유틸은 {

        @Test
        void 매칭된_개수_별로_당첨된_로또를_반환해준다() {
            //given
            List<Integer> winningNumber = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));

            Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
            Lotto lotto2 = new Lotto(List.of(1, 2, 3, 4, 5, 7));
            Lotto lotto3 = new Lotto(List.of(1, 2, 3, 4, 7, 8));
            Lotto lotto4 = new Lotto(List.of(1, 2, 3, 7, 8, 9));
            Lotto lotto5 = new Lotto(List.of(1, 2, 3, 4, 5, 12));
            List<Lotto> boughtLottos = new ArrayList<>(
                    List.of(lotto1, lotto2, lotto3, lotto4, lotto5)
            );

            int bonusNumber = 12;

            //when
            Map<MatchingCount, Integer> winningList = LottoWinningRateUtil.getMatchingSituation(winningNumber, boughtLottos, bonusNumber);


            //then
            assertThat(winningList)
                    .containsEntry(MatchingCount.SIX, 1)
                    .containsEntry(MatchingCount.FIVE, 1)
                    .containsEntry(MatchingCount.FOUR, 1)
                    .containsEntry(MatchingCount.THREE, 1)
                    .containsEntry(MatchingCount.FIVE_BONUS, 1);
        }

        @Test
        void 당첨된_로또_상금의_수익률을_계산한다() {
            //given
            String moneyAmount = "8000";
            List<Integer> winningNumber = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
            Lotto lotto1 = new Lotto(List.of(1, 2, 3, 14, 15, 16));
            Lotto lotto2 = new Lotto(List.of(11, 12, 13, 14, 15, 16));
            Lotto lotto3 = new Lotto(List.of(12, 13, 14, 15, 16, 17));
            Lotto lotto4 = new Lotto(List.of(13, 14, 15, 16, 17, 18));
            Lotto lotto5 = new Lotto(List.of(7, 8, 9, 10, 11, 12));
            Lotto lotto6 = new Lotto(List.of(23, 24, 25, 26, 27, 28));
            Lotto lotto7 = new Lotto(List.of(21, 22, 23, 24, 25, 26));

            List<Lotto> boughtLottos = new ArrayList<>(
                    List.of(lotto1, lotto2, lotto3, lotto4, lotto5, lotto6, lotto7)
            );

            int bonusNumber = 12;
            double winMoney = 5000.0;
            double resultRate = Math.round(winMoney / Double.parseDouble(moneyAmount) * 100) / 100.0;

            Map<MatchingCount, Integer> matchingSituation = LottoWinningRateUtil.getMatchingSituation(winningNumber, boughtLottos, bonusNumber);

            //when
            double returnRate = LottoWinningRateUtil.getReturnRate(matchingSituation, Integer.parseInt(moneyAmount));

            //then
            assertThat(returnRate).isEqualTo(resultRate);
        }
    }
}