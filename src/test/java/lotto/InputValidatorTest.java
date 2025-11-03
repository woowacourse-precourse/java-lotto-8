package lotto;

import lotto.view.InputView;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

import java.lang.reflect.Method;

public class InputValidatorTest {

    private final InputView inputView = new InputView();

    @Test
    void 금액이_1000원_단위가_아니면_예외발생() throws Exception {
        Method method = InputView.class.getDeclaredMethod("validatePurchaseAmount", String.class);
        method.setAccessible(true);

        Throwable thrown = catchThrowable(() -> method.invoke(inputView, "1200"));
        Throwable cause = thrown.getCause();

        assertThat(cause)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1,000원");
    }

    @Test
    void 금액이_음수면_예외발생() throws Exception {
        Method method = InputView.class.getDeclaredMethod("validatePurchaseAmount", String.class);
        method.setAccessible(true);

        Throwable thrown = catchThrowable(() -> method.invoke(inputView, "-5000"));
        Throwable cause = thrown.getCause();

        assertThat(cause)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("양수");
    }

    @Test
    void 정상적인_입력은_정수로_반환된다() throws Exception {
        Method method = InputView.class.getDeclaredMethod("validatePurchaseAmount", String.class);
        method.setAccessible(true);

        int result = (int) method.invoke(inputView, "8000");
        assertThat(result).isEqualTo(8000);
    }
}
