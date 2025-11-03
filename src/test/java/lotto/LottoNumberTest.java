package lotto;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoNumberTest {

    @DisplayName("쉼표로 구분된 문자열을 정수 리스트로 변환한다.")
    @Test
    void 쉼표로_구분된_문자열을_정수_리스트로_변환한다() {
        String input = "1, 2, 3, 4, 5, 6";
        List<Integer> numbers = LottoNumber.parse(input);
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("숫자가 아닌 값이 포함되면 예외가 발생한다.")
    @Test
    void 숫자가_아닌_값이_포함되면_예외가_발생한다() {
        String input = "1,2,3,4,5,a";

        assertThatThrownBy(() -> LottoNumber.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.NUMBERS_NOT_NUMERIC.getMessage());
    }
}
