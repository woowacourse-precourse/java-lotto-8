package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import lotto.util.ExceptionMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("로또 구매 금액 테스트")
public class PurchaseAmountTest {

    @Nested
    @DisplayName("구매 금액의 문자열 입력 검증")
    class StringPurchaseAmountTest {

        @DisplayName("빈 입력에 대한 예외처리")
        @Test
        void emptyInputTest() {
            assertThatThrownBy(() -> {
                new PurchaseAmount("");
            }).isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ExceptionMessages.BLANK_INPUT.get());
        }

        @DisplayName("공백 입력에 대한 예외처리")
        @Test
        void blankInputTest() {
            assertThatThrownBy(() -> {
                new PurchaseAmount(" ");
            }).isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ExceptionMessages.BLANK_INPUT.get());
        }

        @DisplayName("null 입력에 대한 예외처리")
        @Test
        void nullInputTest() {
            assertThatThrownBy(() -> {
                new PurchaseAmount(null);
            }).isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ExceptionMessages.NULL_INPUT.get());
        }

    }

    @Nested
    @DisplayName("구매 금액 검증")
    class IntPurchaseAmountTest {

        @Test
        @DisplayName("1000원으로 나누어 떨어지지 않는 경우 예외처리")
        void divisibleByUnitTest() {
            assertThatThrownBy(() -> {
                new PurchaseAmount("1010");
            }).isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ExceptionMessages.WRONG_PURCHASE_UNIT_INPUT.get());
        }

        @Test
        @DisplayName("1000원 이하 금액 입력 예외처리")
        void lessThanMinimumTest() {
            assertThatThrownBy(() -> {
                new PurchaseAmount("900");
            }).isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ExceptionMessages.LESS_THAN_MINIMUM.get());
        }

        @Test
        @DisplayName("최대 금액 이상 입력 예외처리")
        void moreThanMinimumTest() {
            assertThatThrownBy(() -> {
                new PurchaseAmount("3000000000");
            }).isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ExceptionMessages.MORE_THAN_MAXIMUM.get());
        }

        @Test
        @DisplayName("정상 입력 처리 확인")
        void normalInputTest() {
            PurchaseAmount purchaseAmount = new PurchaseAmount("30000");
            assertThat(purchaseAmount).extracting("value").isEqualTo(30000);
        }
    }

}
