package lotto.view;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.*;

class InputValidatorTest {

    // [기능 1-1 테스트]
    @Test
    void 정상적인_금액이면_정수로_반환된다() {
        int result = InputValidator.validatePurchaseAmount("8000");
        assertThat(result).isEqualTo(8000);
    }

    @Test
    void 숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validatePurchaseAmount("8천원"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자");
    }

    @Test
    void 음수면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validatePurchaseAmount("-1000"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0보다 커야");
    }

    @Test
    void 천원단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validatePurchaseAmount("850"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1,000원 단위");
    }

    // [기능 1-2 테스트]
    @Test
    void 쉼표로_구분된_6개의_숫자가_정상_입력되면_리스트로_반환된다() {
        List<Integer> result = InputValidator.validateWinningNumbers("1,2,3,4,5,6");
        assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    void 당첨번호가_6개가_아니면_예외발생() {
        assertThatThrownBy(() -> InputValidator.validateWinningNumbers("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("6개");
    }

    @Test
    void 당첨번호에_중복이_있으면_예외발생() {
        assertThatThrownBy(() -> InputValidator.validateWinningNumbers("1,2,3,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    @Test
    void 당첨번호가_1에서_45_범위를_벗어나면_예외발생() {
        assertThatThrownBy(() -> InputValidator.validateWinningNumbers("0,2,3,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45");
    }

    @Test
    void 입력값이_비어있으면_예외발생() {
        assertThatThrownBy(() -> InputValidator.validateWinningNumbers(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어");
    }

    // [기능 1-3 테스트]
    @Test
    void 정상적인_보너스번호_입력() {
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = InputValidator.validateBonusNumber("7", winning);
        assertThat(bonus).isEqualTo(7);
    }

    @Test
    void 보너스번호가_숫자가_아니면_예외() {
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        assertThatThrownBy(() -> InputValidator.validateBonusNumber("a", winning))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자");
    }

    @Test
    void 보너스번호가_범위를_벗어나면_예외() {
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        assertThatThrownBy(() -> InputValidator.validateBonusNumber("46", winning))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45");
    }

    @Test
    void 보너스번호가_당첨번호와_중복되면_예외() {
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        assertThatThrownBy(() -> InputValidator.validateBonusNumber("6", winning))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }



}
