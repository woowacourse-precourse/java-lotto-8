package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoNumberParserTest {

    @DisplayName("쉼표로 구분된 숫자를 파싱한다.")
    @Test
    void 쉼표로_구분된_숫자를_파싱한다() {
        List<Integer> numbers = LottoNumberParser.parse("1,2,3,4,5,6");
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("공백이 포함된 숫자를 파싱한다.")
    @Test
    void 공백이_포함된_숫자를_파싱한다() {
        List<Integer> numbers = LottoNumberParser.parse("1, 2, 3, 4, 5, 6");
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("숫자가 아닌 문자가 포함되면 예외가 발생한다.")
    @Test
    void 숫자가_아닌_문자가_포함되면_예외가_발생한다() {
        assertThatThrownBy(() -> LottoNumberParser.parse("1,2,a,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("빈 값이 포함되면 예외가 발생한다.")
    @Test
    void 빈_값이_포함되면_예외가_발생한다() {
        assertThatThrownBy(() -> LottoNumberParser.parse("1,2,,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("빈 문자열이면 예외가 발생한다.")
    @Test
    void 빈_문자열이면_예외가_발생한다() {
        assertThatThrownBy(() -> LottoNumberParser.parse(""))
                .isInstanceOf(IllegalArgumentException.class);
    }
}

