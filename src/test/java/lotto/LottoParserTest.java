package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.util.LottoParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoParserTest {
    @DisplayName("쉼표 구분 문자열을 숫자 리스트로 파싱한다")
    @Test
    void parseWinningNumbers_valid() {
        List<Integer> numbers = LottoParser.parseWinningNumbers("1,2,3,4,5,6");
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("공백을 포함해도 정상 파싱된다")
    @Test
    void parseWinningNumbers_with_spaces() {
        List<Integer> numbers = LottoParser.parseWinningNumbers(" 1 , 2 , 3 , 4 , 5 , 6 ");
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("보너스 번호를 int로 파싱한다")
    @Test
    void parseBonusNumber_valid() {
        int bonus = LottoParser.parseBonusNumber(" 7 ");
        assertThat(bonus).isEqualTo(7);
    }

    @DisplayName("보너스 번호가 숫자가 아니면 NumberFormatException을 던진다")
    @Test
    void parseBonusNumber_invalid() {
        assertThatThrownBy(() -> LottoParser.parseBonusNumber("a"))
                .isInstanceOf(NumberFormatException.class);
    }

    @DisplayName("null이나 빈 문자열 입력 시 예외 발생")
    @Test
    void parseBonusNumber_null_or_empty() {
        assertThatThrownBy(() -> LottoParser.parseBonusNumber(null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> LottoParser.parseBonusNumber(" "))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
