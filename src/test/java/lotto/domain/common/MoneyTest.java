package lotto.domain.common;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class MoneyTest {
    private static void assertThatMoney(Money money, Number expected) {
        if (expected instanceof Double var) {
            assertThat(money.value().compareTo(BigDecimal.valueOf(var)) == 0).isTrue();
            return;
        }
        assertThat(money.value().compareTo(BigDecimal.valueOf((Long) expected)) == 0).isTrue();
    }

    @Test
    void zero() {
        assertThatMoney(Money.zero(), 0L);
    }

    @Test
    void div() {
        // give
        Money money1 = Money.from(8_000L);
        Money money2 = Money.from(5_000L);

        // when
        Money div1 = money2.div(money1);

        // then
        assertThatMoney(div1, 0.625);
    }

    @Test
    void mul() {
        // give
        Money money1 = Money.from(1_000L);
        Money money2 = Money.from(5L);

        // when
        Money mul1 = money1.mul(money2);
        Money mul2 = money2.mul(money1);

        // then
        assertThatMoney(mul1, 5_000L);
        assertThat(mul1).isEqualTo(mul2);
    }

    @Test
    void mulByQuantity() {
        // give
        Money money = Money.from(1_000L);
        Quantity quantity = Quantity.from(5L);

        // when
        Money mul = money.mul(quantity);

        //then
        assertThat(mul).isEqualTo(Money.from(5_000L));


    }

    @Test
    void add() {
        // give
        Money money1 = Money.from(8_000L);
        Money money2 = Money.from(5_000L);

        // when
        Money add1 = money1.add(money2);
        Money add2 = money2.add(money1);

        // then
        assertThatMoney(add1, 13_000L);
        assertThat(add1).isEqualTo(add2);
    }

    @Test
    void sub() {
        // give
        Money money1 = Money.from(8_000L);
        Money money2 = Money.from(5_000L);

        // when
        Money sub1 = money1.sub(money2);
        Money sub2 = money2.sub(money1);

        // then
        assertThatMoney(sub1, 3_000L);
        assertThatMoney(sub2, -3_000L);
    }

    @Test
    void mod() {
        // give
        Money money1 = Money.from(8_000L);
        Money money2 = Money.from(5_000L);

        // when
        Money mod1 = money1.mod(money2);
        Money mod2 = money2.mod(money1);

        // then
        assertThatMoney(mod1, 3_000L);
        assertThatMoney(mod2, 5_000L);
    }

    @Test
    void gt() {
        // give
        Money money1 = Money.from(8_000L);
        Money money2 = Money.from(5_000L);

        // when
        boolean greatThan = money1.lt(money2);
        boolean lessThan = money2.lt(money1);
        boolean equals = money1.lt(money1);

        // then
        assertThat(greatThan).isFalse();
        assertThat(lessThan).isTrue();
        assertThat(equals).isFalse();
    }


}
