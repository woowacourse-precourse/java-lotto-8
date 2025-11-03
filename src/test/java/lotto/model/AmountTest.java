package lotto.model;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("Amount 클래스")
class AmountTest {

    @Nested
    @DisplayName("객체 생성 테스트코드")
     class CreateAmount {

        @Test
        @DisplayName("1000원 단위의 양수 금액 입력 시 객체 생성을 성공한다.")
        void givenValidAmount() {
            //given
            int validAmount = 5000;

            //when&then
            assertThatCode(() -> new Amount(validAmount))
                    .doesNotThrowAnyException();
        }

        @Test
        @DisplayName("금액으로 0 이하의 값을 입력시 예외가 발생한다.")
        void givenZeroOrNegativeAmount() {
            //given
            int invalidAmount = -1000;

            //when&then
            assertThatThrownBy(() -> new Amount(invalidAmount))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR] 구입금액은 0보다 커야 합니다.");
        }

        @Test
        @DisplayName("금액이 1000원 단위가 아닌 경우 예외가 발생한다.")
        void givenNonMultipleOf1000Amount() {
            //given
            int invalidAmount = 8700;

            //when&then
            assertThatThrownBy(() -> new Amount(invalidAmount))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR] 구입금액은 1000원 단위여야 합니다.");
        }
    }
}
