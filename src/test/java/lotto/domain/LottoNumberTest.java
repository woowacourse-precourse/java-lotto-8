package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoNumberTest {

    @Test
    void 숫자가_정상적으로_만들어진다() {
        LottoNumber lottoNumber = new LottoNumber(1);

        assertThat(lottoNumber.toInt()).isEqualTo(1);
    }

    @ValueSource(ints = {0, 46})
    @ParameterizedTest
    void 숫자가_1_45사이의_숫자인지_검증(int number) {
        assertThatIllegalArgumentException().isThrownBy(() -> new LottoNumber(number));
    }
}