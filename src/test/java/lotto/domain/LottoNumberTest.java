package lotto.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class LottoNumberTest {

    @Test
    void 숫자는_1에서_45_사이가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> LottoNumber.of(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");

        assertThatThrownBy(() -> LottoNumber.of(46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 같은_값은_동일한_로또번호로_간주된다() {
        LottoNumber a = LottoNumber.of(10);
        LottoNumber b = LottoNumber.of(10);

        assertThat(a).isEqualTo(b);
        assertThat(a.hashCode()).isEqualTo(b.hashCode());
    }

    @Test
    void 정렬이_가능하다() {
        LottoNumber small = LottoNumber.of(1);
        LottoNumber large = LottoNumber.of(45);

        assertThat(small.compareTo(large)).isLessThan(0);
        assertThat(large.compareTo(small)).isGreaterThan(0);
    }
}
