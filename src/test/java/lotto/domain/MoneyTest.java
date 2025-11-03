package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class MoneyTest {
    private static final String VALID_NUMBER = "1000";
    private static final String INVALID_NUMBER = "3500";
    private static final String NEGATIVE_NUMBER = "-1";
    private static final String NOT_NUMBER = "a";
    private static final String BLANK = "";

    @Test
    void 문자열를_매개변수로_받아_금액을_생성한다() {
        Money money = Money.from(VALID_NUMBER);

        assertThat(money).isEqualTo(Money.from(VALID_NUMBER));
    }

    @Test
    void 범위_보다_작은_숫자가_들어오면_예외를_던진다() {
        assertThatThrownBy(() -> Money.from(NEGATIVE_NUMBER))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 금액은 양수여야 합니다");
    }

    @Test
    void 숫자가_아닌_문자가_들어오면_예외를_던진다() {
        assertThatThrownBy(() -> Money.from(NOT_NUMBER))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 금액은 숫자여야 합니다");
    }

    @Test
    void 공백이_들어오면_예외를_던진다() {
        assertThatThrownBy(() -> Money.from(BLANK))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 금액은 공백일 수 없습니다");
    }

    @Test
    void 구매_금액이_로또_가격으로_나누어_떨어지지_않을_경우_예외를_던진다() {
        assertThatThrownBy(() -> Money.from(INVALID_NUMBER))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 로또 가격의 배수여야 합니다");
    }

    @Test
    void add_메서드는_금액을_더해서_반환한다() {
        Money money1 = Money.from("3000");
        Money money2 = Money.from("2000");
        Money sum = Money.from("0");

        sum = sum.add(money1).add(money2);

        assertThat(sum).isEqualTo(Money.from("5000"));
    }

    @Test
    void divide_메서드는_금액을_나눈_값을_반환한다() {
        Money money1 = Money.from("3000");
        Money money2 = Money.from("1000");

        long result = money1.divide(money2);

        assertThat(result).isEqualTo(3);
    }
}
