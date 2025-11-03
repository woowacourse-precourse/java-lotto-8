package validation;

import static org.junit.jupiter.api.Assertions.*;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PurchaseValidationTest {

    private final PurchaseValidation purchaseValidation = new PurchaseValidation();

    @DisplayName("구매 금액 입력 시 음수값, 숫자 형변환이 안되는 경우 false가 나오는지 검사")
    @Test
    void isPositiveInteger() {
        // given
        String p1 = "10000";
        String p2 = "20000";
        String p3 = "-80000";
        String p4 = "10000s";

        // when & then
        Assertions.assertThat(purchaseValidation.isPositiveInteger(p1)).isTrue();
        Assertions.assertThat(purchaseValidation.isPositiveInteger(p2)).isTrue();
        Assertions.assertThat(purchaseValidation.isPositiveInteger(p3)).isFalse();
        Assertions.assertThat(purchaseValidation.isPositiveInteger(p4)).isFalse();
    }
}