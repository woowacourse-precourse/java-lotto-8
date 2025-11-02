package lotto;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InputViewTest {

    @Test
    void 구입_금액_음수_입력_시_예외_발생() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> InputView.validPurchasePrice("-1000"));
        assertEquals("[ERROR] 구입 금액은 음수일 수 없습니다.", ex.getMessage());
    }

    @Test
    void 구입_금액_0원_입력_시_예외_발생() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> InputView.validPurchasePrice("0"));
        assertEquals("[ERROR] 구입 금액은 0원일 수 없습니다.", ex.getMessage());
    }

    @Test
    void 구입_금액_1000_단위_아니면_예외_발생() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> InputView.validPurchasePrice("1500"));
        assertEquals("[ERROR] 구입 금액은 1,000원 단위여야 합니다.", ex.getMessage());
    }

    @Test
    void 구입_금액에_숫자가_아닌_입력_시_예외_발생() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> InputView.validPurchasePrice("abc"));
        assertEquals("[ERROR] 숫자여야 합니다.", ex.getMessage());
    }

    @Test
    void 당첨_번호_6개_미만이면_예외_발생() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> InputView.validWinnerNumbers("1,2,3,4,5"));
        assertEquals("[ERROR] 번호는 6개여야 합니다.", ex.getMessage());
    }

    @Test
    void 당첨_번호_범위_벗어나면_예외_발생() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> InputView.validWinnerNumbers("1,2,3,4,5,46"));
        assertEquals("[ERROR] 번호는 1과 45 사이여야 합니다.", ex.getMessage());
    }

    @Test
    void 당첨_번호_중복_시_예외_발생() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> InputView.validWinnerNumbers("1,2,3,4,5,5"));
        assertEquals("[ERROR] 번호는 중복될 수 없습니다.", ex.getMessage());
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호 중복 시 예외 발생")
    void testValidBonusNumberDuplicate() {
        Lotto winner = new Lotto(List.of(1,2,3,4,5,6));
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> InputView.validBonusNumber("3", winner));
        assertEquals("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.", ex.getMessage());
    }
}
