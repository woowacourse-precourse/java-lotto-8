package lotto.domain.common;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class MoneyTest {
    private static void assertThatMoney(Money money,  Number expected) {
        if (expected instanceof Integer val) {
            assertThat(money).isEqualTo(createMoney(val));
            return;
        }
        Double dValue = (Double) expected;
        assertThat(money).isEqualTo(createMoney(dValue));
    }
    private static Money createMoney(int value) {
        return Money.from(BigDecimal.valueOf(value));
    }
    private static Money createMoney(double value) {
        return Money.from(BigDecimal.valueOf(value));
    }
    @Test
    void zero() {
        assertThatMoney(Money.zero(), 0);
    }

    @Test
    void div() {
        // give
        Money money1 = createMoney(8000);
        Money money2 = createMoney(5000);

        // when
        Money div1 = money2.div(money1);
        System.out.println(div1.getMoney());
        Money money = createMoney(13213213);
        Money div = money.div(money2);
        System.out.println(div.getMoney());
        System.out.println(13213213.0 / 5000.0);
        // then
        assertThatMoney(div1, 0.625);
    }

    @Test
    void mul() {
         // give
        Money money1 = createMoney(1000);
        Money money2 = createMoney(5);

        // when
        Money mul1 = money1.mul(money2);
        Money mul2 = money2.mul(money1);

        // then
        assertThatMoney(mul1, 5000);
        assertThat(mul1).isEqualTo(mul2);
    }

    @Test
    void mulByQuantity() {
        // give
        Money money = createMoney(1000);
        Quantity quantity = Quantity.from(BigDecimal.valueOf(5));

        // when
        Money mul = money.mul(quantity);

        //then
        assertThat(mul).isEqualTo(createMoney(5000));


    }

    @Test
    void add() {
        // give
        Money money1 = createMoney(8000);
        Money money2 = createMoney(5000);

        // when
        Money add1 = money1.add(money2);
        Money add2 = money2.add(money1);

        // then
        assertThatMoney(add1, 13000);
        assertThat(add1).isEqualTo(add2);
    }

    @Test
    void sub() {
        // give
        Money money1 = createMoney(8000);
        Money money2 = createMoney(5000);

        // when
        Money sub1 = money1.sub(money2);
        Money sub2 = money2.sub(money1);

        // then
        assertThatMoney(sub1, 3000);
        assertThatMoney(sub2, -3000);
    }

    @Test
    void mod() {
        // give
        Money money1 = createMoney(8000);
        Money money2 = createMoney(5000);

        // when
        Money mod1 = money1.mod(money2);
        Money mod2 = money2.mod(money1);

        // then
        assertThatMoney(mod1, 3000);
        assertThatMoney(mod2, 5000);
    }

    @Test
    void gt() {
        // give
        Money money1 = createMoney(8000);
        Money money2 = createMoney(5000);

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
