package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.domain.vo.LottoNumber;
import org.junit.jupiter.api.Test;

class LottoNumberTest {

    @Test
    void 로또번호가_정상_범위이면_생성된다() {
        LottoNumber lottoNumber = new LottoNumber(1);
        assertThat(lottoNumber.value()).isEqualTo(1);

        LottoNumber lottoNumberMax = new LottoNumber(45);
        assertThat(lottoNumberMax.value()).isEqualTo(45);
    }

    @Test
    void 로또번호가_범위를_벗어나면_예외() {
        assertThatThrownBy(() -> new LottoNumber(0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new LottoNumber(46))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
