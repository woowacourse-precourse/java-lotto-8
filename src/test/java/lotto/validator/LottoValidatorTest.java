package lotto.validator;

import static lotto.common.TestConstants.ERROR_MESSAGE_PREFIX;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.validator.LottoValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoValidatorTest {

    @DisplayName("유효한_로또_번호면_검증에_성공한다")
    @Test
    void 유효한_로또_번호면_검증에_성공한다() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // when & then
        assertThatCode(() -> LottoValidator.validate(numbers))
                .doesNotThrowAnyException();
    }

    @DisplayName("로또_번호의_개수가_6개가_넘어가면_예외가_발생한다")
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7);

        // when & then
        assertThatThrownBy(() -> LottoValidator.validateSizeIsSix(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE_PREFIX);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        // given
        List<Integer> numbers = List.of(1, 1, 2, 3, 4, 5);

        // when & then
        assertThatThrownBy(() -> LottoValidator.validateNoDuplicateNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE_PREFIX);
    }

    @DisplayName("로또_번호가_1보다_작거나_45보다_크면_예외가_발생한다")
    @Test
    void 로또_번호가_1보다_작거나_45보다_크면_예외가_발생한다() {
        // given
        List<Integer> numbers = List.of(0, 1, 2, 3, 4, 5);

        // when & then
        assertThatThrownBy(() -> LottoValidator.validateNumberRange(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE_PREFIX);
    }

    @DisplayName("로또_번호_목록이_null이면_예외가_발생한다")
    @Test
    void 로또_번호_목록이_null이면_예외가_발생한다() {
        // given
        List<Integer> numbers = null;

        // when & then
        assertThatThrownBy(() -> LottoValidator.validateNotNullOrEmpty(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE_PREFIX);
    }

    @DisplayName("로또_번호_목록이_비어있으면_예외가_발생한다")
    @Test
    void 로또_번호_목록이_비어있으면_예외가_발생한다() {
        // given
        List<Integer> numbers = List.of();

        // when & then
        assertThatThrownBy(() -> LottoValidator.validateNotNullOrEmpty(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE_PREFIX);
    }

    @DisplayName("로또_번호_묶음이_null이면_예외가_발생한다")
    @Test
    void 로또_번호_묶음이_null이면_예외가_발생한다() {
        // given
        List<Lotto> lottos = null;

        // when & then
        assertThatThrownBy(() -> LottoValidator.validateLottosNotNullOrEmpty(lottos))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE_PREFIX);
    }

    @DisplayName("로또_번호_묶음이_비어있으면_예외가_발생한다")
    @Test
    void 로또_번호_묶음이_비어있으면_예외가_발생한다() {
        // given
        List<Lotto> lottos = List.of();

        // when & then
        assertThatThrownBy(() -> LottoValidator.validateLottosNotNullOrEmpty(lottos))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE_PREFIX);
    }
}
