package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.common.exception.LottoException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoNumberTest {

    @Test
    void 로또_번호_객체_생성() {
        // given
        final int value = 1;

        // when
        final LottoNumber lottoNumber = new LottoNumber(value);

        // then
        assertThat(lottoNumber.getValue()).isEqualTo(1);
    }

    @ValueSource(ints = {0, 46})
    @ParameterizedTest(name = "입력: {0}")
    void 예외_로또_번호가_범위_밖인_경우(final int input) {
        // when & then
        assertThatThrownBy(() -> new LottoNumber(input))
                .isInstanceOf(LottoException.class)
                .hasMessageContaining("로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @Test
    void 같은_값이면_equals_는_true() {
        // given
        final LottoNumber number1 = new LottoNumber(7);
        final LottoNumber number2 = new LottoNumber(7);

        // then
        assertThat(number1.equals(number2)).isTrue();
        assertThat(number1).isEqualTo(number2);
    }

    @Test
    void 다른_값이면_equals_는_false() {
        // given
        final LottoNumber number1 = new LottoNumber(7);
        final LottoNumber number2 = new LottoNumber(8);

        // then
        assertThat(number1.equals(number2)).isFalse();
        assertThat(number1).isNotEqualTo(number2);
    }

    @Test
    void 같은_값이면_hashCode_도_같다() {
        // given
        final LottoNumber number1 = new LottoNumber(7);
        final LottoNumber number2 = new LottoNumber(7);

        // then
        assertThat(number1.hashCode()).hasSameHashCodeAs(number2.hashCode());
    }

    @Test
    void 다른_값이면_hashCode_가_다르다() {
        // given
        final LottoNumber number1 = new LottoNumber(7);
        final LottoNumber number2 = new LottoNumber(8);

        // then
        assertThat(number1.hashCode()).isNotEqualTo(number2.hashCode());
    }

    @Test
    void null과_비교하면_false() {
        // given
        final LottoNumber number = new LottoNumber(7);

        // then
        assertThat(number).isNotNull();
    }

    @Test
    void 다른_타입과_비교하면_false() {
        // given
        final LottoNumber number = new LottoNumber(7);
        final String other = "7";

        // then
        assertThat(number).isNotEqualTo(other);
    }
}