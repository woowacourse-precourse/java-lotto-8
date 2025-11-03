package lotto.view;

import static lotto.message.ExceptionMessage.AMOUNT_NUMBER_EXCEPTION_MESSAGE;
import static lotto.message.ExceptionMessage.EMPTY_EXCEPTION_MESSAGE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.domain.Amount;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;

public class InputViewTest {

    @Test
    void 구매금액_입력_결과_확인() {
        setInput("8000");
        InputView inputView = new InputView();
        Amount result = inputView.getAmount();
        assertThat(result.getCount())
                .isEqualTo(8);
    }


    @Test
    void 구매금액이_비어있을_시_예외_처리() {
        String input = "\n";
        setInput(input);
        InputView inputView = new InputView();
        assertThatThrownBy(inputView::getAmount)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(EMPTY_EXCEPTION_MESSAGE.getMessage());
    }

    @Test
    void 구매금액을_0으로_등록시_예외_처리() {
        setInput("0");
        InputView inputView = new InputView();
        assertThatThrownBy(inputView::getAmount)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(AMOUNT_NUMBER_EXCEPTION_MESSAGE.getMessage());
    }

    @Test
    void 구메금액이_1000단위가_아닐_시_예외_처리() {
        setInput("1234");
        InputView inputView = new InputView();
        assertThatThrownBy(inputView::getAmount)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(AMOUNT_NUMBER_EXCEPTION_MESSAGE.getMessage());
    }

    private void setInput(final String... input) {
        byte[] bytes = String.join(System.lineSeparator(), input).getBytes();
        System.setIn(new ByteArrayInputStream(bytes));
    }
}
