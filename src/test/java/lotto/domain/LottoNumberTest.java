package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoNumberTest {

    @ParameterizedTest
    @ValueSource(ints = {1, 5, 40, 45})
    void 팩토리메서드_from으로_인스턴스를_생성한다(int number) {
        // when
        LottoNumber lottoNumber = LottoNumber.from(number);

        // then
        assertThat(lottoNumber).isNotNull();
    }

    @ParameterizedTest
    @ValueSource(strings = {"1", "5", "45"})
    void string값을_가지고_팩토리메서드_fromInput을_통해_인스턴스를_생성한다(String numberInput) {
        // when
        LottoNumber lottoNumber = LottoNumber.fromInput(numberInput);

        // then
        assertThat(lottoNumber).isNotNull();
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 46})
    void 로또번호_범위_외의_숫자가_들어오면_예외가_발생한다(int number) {
        // when & then
        assertThatThrownBy(() -> LottoNumber.from(number))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("숫자는 1부터 45 범위만 가능합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"일", "이십3"})
    void 정수가_아닌_문자열이_들어오면_예외가_발생한다(String numberInput) {
        // when & then
        assertThatThrownBy(() -> LottoNumber.fromInput(numberInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("숫자만 입력할 수 있습니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {" ", ""})
    void 공백이_들어오면_예외가_발생한다(String numberInput) {
        // when & then
        assertThatThrownBy(() -> LottoNumber.fromInput(numberInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("숫자만 입력할 수 있습니다.");
    }
}