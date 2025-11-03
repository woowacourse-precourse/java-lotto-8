package lotto.validator;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("소지금 검증 테스트")
class WalletValidatorTest {

    private final WalletValidator validator = WalletValidator.getInstance();

    @Test
    @DisplayName("유효한 금액은 검증 통과")
    void 유효한_금액은_검증_통과() {
        // given
        String validAmount = "8000";

        // when & then
        assertThatCode(() -> validator.validate(validAmount))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("null 입력은 예외 발생")
    void null_입력은_예외_발생() {
        // given
        String nullAmount = null;

        // when & then
        assertThatThrownBy(() -> validator.validate(nullAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("빈 문자열은 예외 발생")
    void 빈_문자열은_예외_발생() {
        // given
        String emptyAmount = "";

        // when & then
        assertThatThrownBy(() -> validator.validate(emptyAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("공백만 있는 문자열은 예외 발생")
    void 공백만_있는_문자열은_예외_발생() {
        // given
        String blankAmount = "   ";

        // when & then
        assertThatThrownBy(() -> validator.validate(blankAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("숫자가 아닌 문자는 예외 발생")
    void 숫자가_아닌_문자는_예외_발생() {
        // given
        String nonNumericAmount = "abc";

        // when & then
        assertThatThrownBy(() -> validator.validate(nonNumericAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("0원은 예외 발생")
    void 영원_입력은_예외_발생() {
        // given
        String zeroAmount = "0";

        // when & then
        assertThatThrownBy(() -> validator.validate(zeroAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("음수는 예외 발생")
    void 음수는_예외_발생() {
        // given
        String negativeAmount = "-1000";

        // when & then
        assertThatThrownBy(() -> validator.validate(negativeAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("1000원 단위가 아닌 금액은 예외 발생")
    void 천원_단위가_아닌_금액은_예외_발생() {
        // given
        String invalidAmount = "1500";

        // when & then
        assertThatThrownBy(() -> validator.validate(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
