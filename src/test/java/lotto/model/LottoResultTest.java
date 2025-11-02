package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoResultTest {

    @Test
    @DisplayName("1등 - 모든 번호 일치")
    void firstPrize_allNumbersMatch() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        LottoWinningNumber winningNumber = new LottoWinningNumber(lotto, 7);

        LottoResult result = LottoResult.getResult(winningNumber, lotto);

        assertThat(result).isEqualTo(LottoResult.FIRST);
    }

    @Test
    @DisplayName("2등 - 5개 번호 일치 + 보너스 번호 일치")
    void secondPrize_fiveNumbersMatchWithBonus() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        LottoWinningNumber winningNumber = new LottoWinningNumber(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7
        );

        LottoResult result = LottoResult.getResult(winningNumber, lotto);

        assertThat(result).isEqualTo(LottoResult.SECOND);
    }

    @Test
    @DisplayName("3등 - 5개 번호 일치, 보너스 번호 불일치")
    void thirdPrize_fiveNumbersMatchWithoutBonus() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));
        LottoWinningNumber winningNumber = new LottoWinningNumber(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7
        );

        LottoResult result = LottoResult.getResult(winningNumber, lotto);

        assertThat(result).isEqualTo(LottoResult.THIRD);
    }

    @Test
    @DisplayName("4등 - 4개 번호 일치")
    void fourthPrize_fourNumbersMatch() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 7, 8));
        LottoWinningNumber winningNumber = new LottoWinningNumber(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7
        );

        LottoResult result = LottoResult.getResult(winningNumber, lotto);

        assertThat(result).isEqualTo(LottoResult.FOURTH);
    }

    @Test
    @DisplayName("5등 - 3개 번호 일치")
    void fifthPrize_threeNumbersMatch() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 7, 8, 9));
        LottoWinningNumber winningNumber = new LottoWinningNumber(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7
        );

        LottoResult result = LottoResult.getResult(winningNumber, lotto);

        assertThat(result).isEqualTo(LottoResult.FIFTH);
    }

    @Test
    @DisplayName("꽝 - 3개 미만 번호 일치")
    void lose_lessThanThreeNumbersMatch() {
        Lotto lotto = new Lotto(List.of(1, 2, 7, 8, 9, 10));
        LottoWinningNumber winningNumber = new LottoWinningNumber(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7
        );

        LottoResult result = LottoResult.getResult(winningNumber, lotto);

        assertThat(result).isEqualTo(LottoResult.LOSE);
    }

    @Test
    @DisplayName("총 상금 계산")
    void totalPrizeCalculation() {
        BigDecimal total = LottoResult.FIRST.getTotalPrize(2);
        total = total.add(LottoResult.SECOND.getTotalPrize(1));
        assertThat(total).isEqualTo(new BigDecimal("4030000000"));
    }
}
