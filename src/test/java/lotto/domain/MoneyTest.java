package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.common.exception.LottoException;
import org.junit.jupiter.api.Test;

class MoneyTest {

    @Test
    void 구입_금액_객체_생성() {
        // given
        final int value = 1000;

        // when
        final Money money = new Money(value);

        // then
        assertThat(money.getValue()).isEqualTo(1000);
    }

    @Test
    void 예외_구입_금액이_1000원보다_작은_경우() {
        // given
        final int value = 999;

        // when & then
        assertThatThrownBy(() -> new Money(value))
                .isInstanceOf(LottoException.class)
                .hasMessageContaining("구입 금액이 1,000원보다 작을 수 없습니다.");
    }

    @Test
    void 예외_구입_금액이_1000원_단위가_아닌_경우() {
        // given
        final int value = 1100;

        // when & then
        assertThatThrownBy(() -> new Money(value))
                .isInstanceOf(LottoException.class)
                .hasMessageContaining("구입 금액은 1,000원 단위만 가능합니다.");
    }

    @Test
    void 같은_값이면_equals_는_true() {
        // given
        final Money money1 = new Money(1000);
        final Money money2 = new Money(1000);

        // then
        assertThat(money1.equals(money2)).isTrue();
        assertThat(money1).isEqualTo(money2);
    }

    @Test
    void 다른_값이면_equals_는_false() {
        // given
        final Money money1 = new Money(1000);
        final Money money2 = new Money(2000);

        // then
        assertThat(money1.equals(money2)).isFalse();
        assertThat(money1).isNotEqualTo(money2);
    }

    @Test
    void 같은_값이면_hashCode_도_같다() {
        // given
        final Money money1 = new Money(1000);
        final Money money2 = new Money(1000);

        // then
        assertThat(money1.hashCode()).hasSameHashCodeAs(money2.hashCode());
    }

    @Test
    void 다른_값이면_hashCode_가_다르다() {
        // given
        final Money money1 = new Money(1000);
        final Money money2 = new Money(2000);

        // then
        assertThat(money1.hashCode()).isNotEqualTo(money2.hashCode());
    }

    @Test
    void null과_비교하면_false() {
        // given
        final Money money = new Money(1000);

        // then
        assertThat(money).isNotNull();
    }

    @Test
    void 다른_타입과_비교하면_false() {
        // given
        final Money money = new Money(1000);
        final String other = "1000";

        // then
        assertThat(money).isNotEqualTo(other);
    }
}