package lotto.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import lotto.exception.LottoErrorType;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CashTest {

    @Test
    @DisplayName("0 이상의 유효한 현금으로 Cash 객체를 생성한다")
    void createCash_WithValidAmount() {
        // Given
        int initialCash = 5000;

        // When
        Cash cash = new Cash(initialCash);

        // Then
        assertThat(cash.canPurchase(1000)).isTrue();
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -100})
    @DisplayName("음수 금액으로 Cash 생성 시 예외가 발생하며 올바른 메시지를 포함한다")
    void createCash_WithNegativeAmount_ShouldThrowException(int negativeCash) {
        // When & Then
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> new Cash(negativeCash));
        assertThat(e.getMessage()).isEqualTo(LottoErrorType.MONEY_INVALID_VALUE.getMessage());
    }


    @Test
    @DisplayName("현재 현금이 구매 가격보다 많거나 같으면 true를 반환한다")
    void canPurchase_SufficientCash_ShouldReturnTrue() {
        // Given
        Cash cash = new Cash(1000);
        int price = 1000;

        // When & Then
        assertThat(cash.canPurchase(price)).isTrue();
    }

    @Test
    @DisplayName("현재 현금이 구매 가격보다 적으면 false를 반환한다")
    void canPurchase_InsufficientCash_ShouldReturnFalse() {
        // Given
        Cash cash = new Cash(1000);
        int price = 2000;

        // When & Then
        assertThat(cash.canPurchase(price)).isFalse();
    }

    // --- spend Tests ---

    @Test
    @DisplayName("구매 가능할 때 spend() 호출 시 현금이 차감된다")
    void spend_SufficientCash_ShouldDecreaseCash() {
        // Given
        Cash cash = new Cash(10000);
        int price = 3000;

        // When
        cash.spend(price);

        // Then
        assertThat(cash.canPurchase(7000)).isTrue();
        assertThat(cash.canPurchase(7001)).isFalse();
    }

    @Test
    @DisplayName("잔액이 부족할 때 spend() 호출 시 예외가 발생하며 올바른 메시지를 포함한다")
    void spend_InsufficientCash_ShouldThrowException() {
        // Given
        Cash cash = new Cash(5000);
        int price = 6000;

        // When & Then
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> cash.spend(price));
        assertThat(e.getMessage()).isEqualTo(LottoErrorType.CANT_SPEND_MONEY.getMessage());
    }
}