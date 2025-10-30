package lotto.view;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static lotto.enums.ErrorMessages.*;

class InputViewTest {

    private final InputView inputView = new InputView();

    @Test
    @DisplayName("[SUCCESS] 로또 구입 금액은 1_000원 단위여야 한다.")
    void purchase_amount_unit_success() {
        // given
        String rawAmount = "12000";
        long expected = 12_000L;

        // when
        long validatedAmount = inputView.getPurchaseAmount(rawAmount);

        // then
        Assertions.assertThat(validatedAmount).isEqualTo(expected);
    }


    @Test
    @DisplayName("[SUCCESS] 로또 구입 금액은 0원도 가능하다.")
    void purchase_amount_zero() {
        // given
        String rawAmount = "0";
        long expected = 0L;

        // when
        long validatedAmount = inputView.getPurchaseAmount(rawAmount);

        // then
        Assertions.assertThat(validatedAmount).isEqualTo(expected);
    }


    @Test
    @DisplayName("[ERROR] 로또 구입 금액은 1_000원 단위여야 한다.")
    void purchase_amount_unit_error() {
        // given
        String rawAmount = "12345";

        // when & then
        Assertions.assertThatThrownBy(() -> inputView.getPurchaseAmount(rawAmount))
                .hasMessageContaining(UNITS_OF_LOTTO.getMessage())
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    @DisplayName("[ERROR] 로또 구입 금액이 Long 범위를 넘어서면 오류가 발생한다.")
    void purchase_amount_range() {
        // given
        String rawAmount = "124_534_675_765_876_867_234_634_759_212_345";

        // when & then
        Assertions.assertThatThrownBy(() -> inputView.getPurchaseAmount(rawAmount))
                .hasMessageContaining(PURCHASE_AMOUNT_NOT_NUMBER.getMessage())
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    @DisplayName("[ERROR] 문자열이 포함되면 오류가 발생한다.")
    void purchase_amount_not_number() {
        // given
        String rawAmount = "1%2311611";

        // when & then
        Assertions.assertThatThrownBy(() -> inputView.getPurchaseAmount(rawAmount))
                .hasMessageContaining(PURCHASE_AMOUNT_NOT_NUMBER.getMessage())
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("[SUCCESS] 당첨 번호는 1~45 범위의 6개의 숫자여야 한다.")
    void 당첨숫자_6개() {
        // given
        String rawNumbers = "1,2,3,4,5,6";

        // when
        List<Integer> winningNumbers = inputView.getWinningNumbers(rawNumbers);

        // then
        Assertions.assertThat(winningNumbers.size()).isEqualTo(6);
    }

    @Test
    @DisplayName("[ERROR] 당첨 번호 숫자는 중복되지 않는 6개의 숫자여야 한다.")
    void 당첨숫자_중복_x() {
        // given
        String rawNumbers = "1,2,3,4,5,5";

        // when & then
        Assertions.assertThatThrownBy(() -> inputView.getWinningNumbers(rawNumbers))
                .hasMessageContaining(WINNING_NUMBER_NOT_DUPLICATE.getMessage())
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("[ERROR] 당첨 번호 숫자는 빈 문자열이면 예외가 발생한다.")
    void purchaseㅇ_amount_unit_error() {
        // given
        String rawNumbers = "1,2,3,4,5,";

        // when & then
        Assertions.assertThatThrownBy(() -> inputView.getWinningNumbers(rawNumbers))
                .hasMessageContaining(WINNING_NUMBER_NOT_BLANK.getMessage())
                .isInstanceOf(IllegalArgumentException.class);
    }



    @Test
    @DisplayName("[SUCCESS] 보너스 번호는 1~45 범위의 1개의 숫자여야 한다.")
    void 보너스_번호_범위() {
        // given
        String rawNumber = "7";
        int expected = 7;

        // when
        int winningNumbers = inputView.getBonusNumber(rawNumber);

        // then
        Assertions.assertThat(winningNumbers).isEqualTo(expected);
    }

    @Test
    @DisplayName("[ERROR] 보너스 번호에 숫자가 아닌 문자가 포함되면 예외가 발생한다.")
    void 당첨_숫자_정수_x() {
        // given
        String rawNumber = "1,";

        // when & then
        Assertions.assertThatThrownBy(() -> inputView.getBonusNumber(rawNumber))
                .hasMessageContaining(WINNING_NUMBER_NOT_INTEGER.getMessage())
                .isInstanceOf(IllegalArgumentException.class);
    }
}