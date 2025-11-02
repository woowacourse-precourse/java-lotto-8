package lotto.view;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputViewTest {
    private InputView inputView;
    private InputStream originalIn;

    @BeforeEach
    void setUp() {
        inputView = new InputView();
        originalIn = System.in;
    }

    @AfterEach
    void tearDown() {
        System.setIn(originalIn);
    }

    private void setInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
    }

    @DisplayName("정상적인 구입 금액을 읽는다.")
    @Test
    void 정상적인_구입_금액을_읽는다() {
        // given
        setInput("8000\n");

        // when
        int amount = inputView.readPurchaseAmount();

        // then
        assertThat(amount).isEqualTo(8000);
    }

    @DisplayName("숫자가 아닌 구입 금액 입력 시 예외가 발생한다.")
    @Test
    void 숫자가_아닌_구입_금액_입력_시_예외가_발생한다() {
        // given
        setInput("abc\n");

        // when & then
        assertThatThrownBy(() -> inputView.readPurchaseAmount())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("정상적인 당첨 번호를 읽는다.")
    @Test
    void 정상적인_당첨_번호를_읽는다() {
        // given
        setInput("1,2,3,4,5,6\n");

        // when
        List<Integer> numbers = inputView.readWinningNumbers();

        // then
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("쉼표로 구분된 당첨 번호를 읽는다.")
    @Test
    void 쉼표로_구분된_당첨_번호를_읽는다() {
        // given
        setInput("1, 2, 3, 4, 5, 6\n");

        // when
        List<Integer> numbers = inputView.readWinningNumbers();

        // then
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("숫자가 아닌 당첨 번호 입력 시 예외가 발생한다.")
    @Test
    void 숫자가_아닌_당첨_번호_입력_시_예외가_발생한다() {
        // given
        setInput("1,2,3,a,5,6\n");

        // when & then
        assertThatThrownBy(() -> inputView.readWinningNumbers())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("정상적인 보너스 번호를 읽는다.")
    @Test
    void 정상적인_보너스_번호를_읽는다() {
        // given
        setInput("7\n");

        // when
        int bonusNumber = inputView.readBonusNumber();

        // then
        assertThat(bonusNumber).isEqualTo(7);
    }

    @DisplayName("숫자가 아닌 보너스 번호 입력 시 예외가 발생한다.")
    @Test
    void 숫자가_아닌_보너스_번호_입력_시_예외가_발생한다() {
        // given
        setInput("abc\n");

        // when & then
        assertThatThrownBy(() -> inputView.readBonusNumber())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}



