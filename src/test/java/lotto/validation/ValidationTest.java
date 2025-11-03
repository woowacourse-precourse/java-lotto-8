package lotto.validation;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class ValidationTest {

    @Test
    void 문자열이_정상적인_숫자면_예외가_발생하지_않는다() {
        assertThatCode(() -> Validation.validateStringToInteger("123"))
                .doesNotThrowAnyException();
    }

    @Test
    void 문자열이_공백이거나_숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> Validation.validateStringToInteger("12a"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 금액이_로또가격의_배수이면_예외가_발생하지_않는다() {
        assertThatCode(() -> Validation.validateMultipleNumber(2000, 1000))
                .doesNotThrowAnyException();
    }

    @Test
    void 금액이_로또가격의_배수가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> Validation.validateMultipleNumber(1500, 1000))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 문자열이_숫자목록으로_정상_파싱되면_예외가_발생하지_않는다() {
        assertThatCode(() -> Validation.validateStringToListInteger("1,2,3"))
                .doesNotThrowAnyException();
    }

    @Test
    void 구분자_뒤에_공백이_있는_문자열도_정상_처리한다() {
        assertThatCode(() -> Validation.validateStringToListInteger("1, 2, 3"))
                .doesNotThrowAnyException();
    }

    @Test
    void 문자열_목록에_숫자가_아닌_값이_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> Validation.validateStringToListInteger("1,a,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 숫자가_범위_안에_있으면_예외가_발생하지_않는다() {
        assertThatCode(() -> Validation.validateNumberInRange(10, 1, 45))
                .doesNotThrowAnyException();
    }

    @Test
    void 숫자가_범위_밖이면_예외가_발생한다() {
        assertThatThrownBy(() -> Validation.validateNumberInRange(50, 1, 45))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 리스트의_모든_숫자가_범위안에_있으면_예외가_발생하지_않는다() {
        List<Integer> numbers = List.of(1, 20, 30, 40, 45);
        assertThatCode(() -> Validation.validateNumbersInRange(numbers, 1, 45))
                .doesNotThrowAnyException();
    }

    @Test
    void 리스트에_범위밖_숫자가_있으면_예외가_발생한다() {
        List<Integer> numbers = List.of(0, 2, 3, 4, 5, 6);
        assertThatThrownBy(() -> Validation.validateNumbersInRange(numbers, 1, 45))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 리스트_길이가_6이면_예외가_발생하지_않는다() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        assertThatCode(() -> Validation.validateListSize(numbers))
                .doesNotThrowAnyException();
    }

    @Test
    void 리스트_길이가_6이_아니면_예외가_발생한다() {
        List<Integer> numbers = List.of(1, 2, 3);
        assertThatThrownBy(() -> Validation.validateListSize(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 리스트에_중복이_없으면_예외가_발생하지_않는다() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        assertThatCode(() -> Validation.validateDuplicate(numbers))
                .doesNotThrowAnyException();
    }

    @Test
    void 리스트에_중복이_있으면_예외가_발생한다() {
        List<Integer> numbers = List.of(1, 2, 3, 3, 4, 5);
        assertThatThrownBy(() -> Validation.validateDuplicate(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }
}