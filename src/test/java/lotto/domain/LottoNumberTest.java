package lotto.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class LottoNumberTest {

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -1000})
    void 로또_번호가_1_미만이면_예외가_발생한다(int invalidNumber) {
        assertThatThrownBy(() -> new LottoNumber(invalidNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {46, 400, 4700})
    void 로또_번호가_45를_초과하면_예외가_발생한다(int invalidNumber) {
        assertThatThrownBy(() -> new LottoNumber(invalidNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 10, 23, 45})
    void 유효_범위_숫자_테스트(int validNumber) {
        LottoNumber lottoNumber = new LottoNumber(validNumber);

        assertThat(lottoNumber.number()).isEqualTo(validNumber);
    }
}
