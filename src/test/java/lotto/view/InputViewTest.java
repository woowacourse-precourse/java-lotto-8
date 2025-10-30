package lotto.view;

import lotto.strategy.InputStrategy;
import lotto.strategy.TestStrategy;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static lotto.enums.ErrorMessages.*;

class InputViewTest {

    @Test
    @DisplayName("[SUCCESS] 로또 구입 금액은 1_000원 단위여야 한다.")
    void purchase_amount_unit_success() {
        // given
        InputStrategy strategy = new TestStrategy("12000", "1,2,3,4,5,6", "7");
        InputView inputView = new InputView(strategy);

        // when
        long validatedAmount = inputView.getPurchaseAmount();

        // then
        Assertions.assertThat(validatedAmount).isEqualTo(12_000);
    }


    @Test
    @DisplayName("[SUCCESS] 로또 구입 금액은 0원도 가능하다.")
    void purchase_amount_zero() {
        // given
        InputStrategy strategy = new TestStrategy("0", "1,2,3,4,5,6", "7");
        InputView inputView = new InputView(strategy);

        // when
        long validatedAmount = inputView.getPurchaseAmount();

        // then
        Assertions.assertThat(validatedAmount).isEqualTo(0);
    }


    @Test
    @DisplayName("[ERROR] 로또 구입 금액은 1_000원 단위여야 한다.")
    void purchase_amount_unit_error() {
        // given
        InputStrategy strategy = new TestStrategy("12345", "1,2,3,4,5,6", "7");
        InputView inputView = new InputView(strategy);

        // when & then
        Assertions.assertThatThrownBy(inputView::getPurchaseAmount)
                .hasMessageContaining(UNITS_OF_LOTTO.getMessage())
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    @DisplayName("[ERROR] 로또 구입 금액이 범위를 넘어서면 오류가 발생한다.")
    void purchase_amount_range() {
        // given
        InputStrategy strategy = new TestStrategy("124534675765876867243634759212345", "1,2,3,4,5,6", "7");
        InputView inputView = new InputView(strategy);

        // when & then
        Assertions.assertThatThrownBy(inputView::getPurchaseAmount)
                .hasMessageContaining(PURCHASE_AMOUNT_NOT_NUMBER.getMessage())
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    @DisplayName("[ERROR] 문자열이 포함되면 오류가 발생한다.")
    void purchase_amount_not_number() {
        // given
        InputStrategy strategy = new TestStrategy("1%2311611", "1,2,3,4,5,6", "7");
        InputView inputView = new InputView(strategy);

        // when & then
        Assertions.assertThatThrownBy(inputView::getPurchaseAmount)
                .hasMessageContaining(PURCHASE_AMOUNT_NOT_NUMBER.getMessage())
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("[SUCCESS] 당첨 번호는 1~45 범위의 6개의 숫자여야 한다.")
    void 당첨숫자_6개() {
        // given
        InputStrategy strategy = new TestStrategy("12000", "1,2,3,4,5,6", "7");
        InputView inputView = new InputView(strategy);

        // when
        List<Integer> winningNumbers = inputView.getWinningNumbers();

        // then
        Assertions.assertThat(winningNumbers.size()).isEqualTo(6);
    }

    @Test
    @DisplayName("[ERROR] 당첨 번호 숫자는 중복되지 않는 6개의 숫자여야 한다.")
    void 당첨숫자_중복_x() {
        // given
        InputStrategy strategy = new TestStrategy("12000", "1,2,3,4,5,5", "7");
        InputView inputView = new InputView(strategy);

        // when & then
        Assertions.assertThatThrownBy(inputView::getWinningNumbers)
                .hasMessageContaining(WINNING_NUMBER_NOT_DUPLICATE.getMessage())
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("[ERROR] 당첨 번호 숫자는 빈 문자열이면 예외가 발생한다.")
    void purchaseㅇ_amount_unit_error() {
        // given
        InputStrategy strategy = new TestStrategy("12000", "1,2,3,4,5,", "7");
        InputView inputView = new InputView(strategy);

        // when & then
        Assertions.assertThatThrownBy(inputView::getWinningNumbers)
                .hasMessageContaining(WINNING_NUMBER_NOT_BLANK.getMessage())
                .isInstanceOf(IllegalArgumentException.class);
    }



    @Test
    @DisplayName("[SUCCESS] 보너스 번호는 1~45 범위의 1개의 숫자여야 한다.")
    void 보너스_번호_범위() {
        // given
        InputStrategy strategy = new TestStrategy("12000", "1,2,3,4,5,6", "7");
        InputView inputView = new InputView(strategy);

        // when
        int winningNumbers = inputView.getBonusNumber();

        // then
        Assertions.assertThat(winningNumbers).isEqualTo(7);
    }

    @Test
    @DisplayName("[ERROR] 보너스 번호에 숫자가 아닌 문자가 포함되면 예외가 발생한다.")
    void 당첨_숫자_정수_x() {
        // given
        InputStrategy strategy = new TestStrategy("12345", "1,2,3,4,5,6", "7,");
        InputView inputView = new InputView(strategy);


        // when & then
        Assertions.assertThatThrownBy(inputView::getBonusNumber)
                .hasMessageContaining(WINNING_NUMBER_NOT_INTEGER.getMessage())
                .isInstanceOf(IllegalArgumentException.class);
    }
}