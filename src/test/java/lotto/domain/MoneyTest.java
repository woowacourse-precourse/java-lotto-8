package lotto.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;
public class MoneyTest {
    private static final int PRICE_PER_TICKET = 1_000;

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -1_000})
    void 구입_금액이_0_원_이하면_예외가_발생한다(int invalidAmount) {
        assertThatThrownBy(() -> new Money(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 999, 3_300, 5_001})
    void 구입_금액이_1000_원_단위가_아니면_예외가_발생한다(int invalidAmount) {
        assertThatThrownBy(() -> new Money(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {1_000, 4_000, 13_000})
    void 금액으로_로또_구매_개수를_계산한다(int validAmount) {
        Money money = new Money(validAmount);

        int count = money.calculateLottoCount();

        assertThat(count).isEqualTo(validAmount / PRICE_PER_TICKET);
    }
}
