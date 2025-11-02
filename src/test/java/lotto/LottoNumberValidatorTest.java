package lotto;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.exception.LottoNumbersSizeException;
import lotto.model.validator.LottoNumberValidator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class LottoNumberValidatorTest {

    @Test
    void 정상적인_당첨_번호에_대한_테스트() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        assertThatCode(() -> LottoNumberValidator.validateNumbers(numbers))
                .doesNotThrowAnyException();
    }

    @Test
    void 정상적인_보너스_번호에_대한_테스트() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        assertThatCode(() -> LottoNumberValidator.validateBonusNumber(bonusNumber, numbers))
                .doesNotThrowAnyException();
    }

    @ParameterizedTest
    @MethodSource("provideNumbersThatSizeIsDifferent")
    void 당첨_번호가_6개가_아니면_예외가_발생한다(List<Integer> numbers) {
        assertThatThrownBy(() -> LottoNumberValidator.validateNumbers(numbers))
                .isInstanceOf(LottoNumbersSizeException.class);
    }

    private static List<List<Integer>> provideNumbersThatSizeIsDifferent() {
        return List.of(
                List.of(1, 2, 3, 4, 5),
                List.of(1, 2, 3, 4, 5, 6, 7)
        );
    }

    @ParameterizedTest
    @MethodSource("provideDuplicateNumbers")
    void 중복된_당첨_번호가_있으면_예외가_발생한다(List<Integer> numbers) {
        assertThatThrownBy(() -> LottoNumberValidator.validateNumbers(numbers))
                .isInstanceOf(lotto.exception.DuplicateLottoNumbersException.class);
    }

    private static List<List<Integer>> provideDuplicateNumbers() {
        return List.of(
                List.of(1, 2, 3, 4, 5, 1),
                List.of(1, 1, 2, 2, 3, 3),
                List.of(1, 1, 1, 1, 1, 1)
        );
    }

    @ParameterizedTest
    @MethodSource("provideNumbersThatOutOfRange")
    void 당첨_번호가_범위_밖이면_예외가_발생한다(List<Integer> numbers) {
        assertThatThrownBy(() -> LottoNumberValidator.validateNumbers(numbers))
                .isInstanceOf(lotto.exception.LottoNumberOutOfRangeException.class);
    }

    private static List<List<Integer>> provideNumbersThatOutOfRange() {
        return List.of(
                List.of(0, 1, 2, 3, 4, 5),
                List.of(1, 2, 3, 4, 5, 46)
        );
    }

    @ParameterizedTest
    @MethodSource("provideDuplicateBonusNumberWithNumbers")
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다(int bonusNumber, List<Integer> numbers) {
        assertThatThrownBy(() -> LottoNumberValidator.validateBonusNumber(bonusNumber, numbers))
                .isInstanceOf(lotto.exception.DuplicateBonusNumberException.class);
    }

    private static List<Arguments> provideDuplicateBonusNumberWithNumbers() {
        return List.of(
                Arguments.of(1, List.of(1, 2, 3, 4, 5, 6)),
                Arguments.of(6, List.of(1, 2, 3, 4, 5, 6))
        );
    }
}
