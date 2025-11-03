package lotto;

import java.util.List;
import lotto.domain.constant.Errors;
import lotto.util.ParseAny;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ParseAnyTest {
    @Test
    @DisplayName("당첨 번호 파싱 -> 공백이 있어도 리스트 변환")
    void 공백이_있어도_리스트_변환() {
        List<Integer> result = ParseAny.parseWinningNumbers("1,2, 3,4,5, 6");

        assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("당첨 번호 파싱 -> null이나 빈 문자열이면 에러")
    void 빈_문자열이거나_null_이면_에러() {
        assertThatThrownBy(() -> ParseAny.parseWinningNumbers(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.WINNING_NUMBER_NULL);

        assertThatThrownBy(() -> ParseAny.parseWinningNumbers(""))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.WINNING_NUMBER_NULL);
    }

    @Test
    @DisplayName("보너스 번호 파싱 -> 한개만 입력해야한다.")
    void 보너스_번호_한개만_입력해야한다() {
        assertThat(ParseAny.parseBonusNumber("7")).isEqualTo(7);

        assertThatThrownBy(() -> ParseAny.parseBonusNumber("7,8"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.BONUS_NUMBER_SINGLE);

        assertThatThrownBy(() -> ParseAny.parseBonusNumber(""))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.BONUS_NUMBER_NULL);
    }

    @Test
    @DisplayName("숫자가 아닐 경우 에러 메시지가 나타난다.")
    void 숫자_아닐시_에러_메사지_등장한다() {
        assertThatThrownBy(() -> ParseAny.parseInt("as"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(Errors.REQUIRE_NUMBER);
    }
}
