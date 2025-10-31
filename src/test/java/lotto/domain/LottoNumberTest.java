package lotto.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class LottoNumberTest {

    @Test
    void 로또_번호가_1_미만이면_예외가_발생한다() {
        assertThatThrownBy(() -> new LottoNumber(0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호가_45를_초과하면_예외가_발생한다() {
        assertThatThrownBy(() -> new LottoNumber(46))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 유효_범위_숫자_테스트() {
        int validNumber = 7;

        LottoNumber lottoNumber = new LottoNumber(validNumber);

        assertThat(lottoNumber.number()).isEqualTo(validNumber);
    }


}
