package lotto.adapter.in;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

class InputParserTest {

    @DisplayName("문자열을 콤마로 구분하여 정수리스트로 변환한다")
    @Test
    void 당첨번호_파싱_테스트() {
        List<Integer> numbers = InputParser.parseWinningLottoNumbers("1,2,3,4,5,6");
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("공백이_있는_문자열도_정상적으로_파싱된다")
    @Test
    void 당첨번호_파싱_테스트_공백() {
        List<Integer> numbers = InputParser.parseWinningLottoNumbers("1, 2, 3, 4, 5, 6");
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("숫자가_아닌_문자열은_NumberFormatException이_발생한다")
    @Test
    void 당첨번호_파싱_테스트_예외처리() {
        assertThatThrownBy(() -> InputParser.parseWinningLottoNumbers("a,2,3,4,5,6"))
                .isInstanceOf(NumberFormatException.class);
    }
}