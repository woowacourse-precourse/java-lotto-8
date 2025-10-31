package lotto.domain.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class MoneyTest {

    @Nested
    @DisplayName("생성 검증")
    class CreationValidation {

        @ParameterizedTest(name = "[{index}] 음수/0 금액: {0}")
        @ValueSource(longs = {0, -1, -1000, -123000})
        @DisplayName("음수/0 금액은 예외")
        void nonPositive(long amount) {
            assertThatThrownBy(() -> Money.of(amount))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest(name = "[{index}] 1000단위 아님: {0}")
        @ValueSource(longs = {999, 1_400, 12_345})
        @DisplayName("1,000원 단위가 아니면 예외")
        void notMultipleOfThousand(long amount) {
            assertThatThrownBy(() -> Money.of(amount))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("유효 금액이면 생성 성공")
        void success_when_valid_amount() {
            Money money = Money.of(8_000);
            assertThat(money.value()).isEqualTo(8_000L);
        }
    }

    @Nested
    @DisplayName("장수 계산")
    class TicketCount {

        @ParameterizedTest(name = "[{index}] {0}원 → {1}장")
        @CsvSource({
                "1000, 1",
                "8000, 8",
                "123000, 123"
        })
        @DisplayName("유효 금액이면 장수 계산")
        void validTickets(long amount, int expectedTickets) {
            assertThat(Money.of(amount).tickets()).isEqualTo(expectedTickets);
        }

        @Test
        @DisplayName("큰 금액도 안전하게 장수 계산 (long 기반 보관)")
        void ticketsCount_largeAmount_safe() {
            // 충분히 큰(현실적 범위) 금액도 정확히 장수 계산됨
            long large = 9_000_000_000L; // 90억 원
            Money money = Money.of(large);
            assertThat(money.value()).isEqualTo(large);
            assertThat(money.tickets()).isEqualTo((int) (large / 1_000));
        }
    }
}
