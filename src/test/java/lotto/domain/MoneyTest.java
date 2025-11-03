package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class MoneyTest {
    private static final String ERROR_TAG = "[ERROR]";
    private static final int MONEY_PER_LOTTO = 1_000;
    private static final int VALID_AMOUNT = 1_000;
    private static final int INVALID_NEGATIVE = -VALID_AMOUNT;
    private static final int INVALID_NOT_MULTIPLE = 1_500;
    private static final int TOTAL_AMOUNT = 5_000;
    private static final int AMOUNT_COUNT = TOTAL_AMOUNT / MONEY_PER_LOTTO;

    @Test
    @DisplayName("정상 생성 테스트")
    void create() {
        Money money = Money.from(VALID_AMOUNT);
        assertThat(money).isEqualTo(Money.from(VALID_AMOUNT));
    }

    @Test
    @DisplayName("0 미만 예외 발생")
    void failNegative() {
        assertMoneyException(INVALID_NEGATIVE);
    }

    @Test
    @DisplayName("금액 단위(1000) 예외 발생")
    void failNotMultipleOf1000() {
        assertMoneyException(INVALID_NOT_MULTIPLE);
    }

    @Test
    @DisplayName("금액으로 구매 가능한 로또 개수 계산 기능")
    void countOfBuyLotto() {
        Money money = Money.from(TOTAL_AMOUNT);
        int count = money.countOfBuyLotto();
        assertThat(count).isEqualTo(AMOUNT_COUNT);
    }

    @Test
    @DisplayName("더하기 기능")
    public void sum() {
        Money money = Money.from(6000);
        Money actual = money.sum(Money.from(4000));
        assertThat(actual).isEqualTo(Money.from(10000));
    }

    @Test
    @DisplayName("수익률 계산 기능")
    void calculateProfitRate() {
        Money cost =  Money.from(100_000_000);
        Money winningPrize = Money.from(12345_000);
        assertThat(cost.calculateProfitRate(winningPrize)).isEqualTo(12.35);
    }

    private void assertMoneyException(int amount) {
        assertThatThrownBy(() -> Money.from(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ERROR_TAG);
    }
}