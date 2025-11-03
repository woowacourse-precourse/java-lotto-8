package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoNumberTest {
    @Test
    @DisplayName("경계값 1, 45는 생성 성공")
    void boundary_ok() {
        assertThat(new LottoNumber(1).value()).isEqualTo(1);
        assertThat(new LottoNumber(45).value()).isEqualTo(45);
    }

    @Test
    @DisplayName("0, 46은 예외")
    void out_of_range_throw() {
        assertThatThrownBy(() -> new LottoNumber(0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new LottoNumber(46))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("동등성/해시 코드 동작 확인")
    void equals_hash() {
        LottoNumber a = new LottoNumber(10);
        LottoNumber b = new LottoNumber(10);
        assertThat(a).isEqualTo(b);
        assertThat(a.hashCode()).isEqualTo(b.hashCode());
    }
}


