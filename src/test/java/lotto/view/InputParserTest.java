package lotto.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class InputParserTest {

    @Test
    @DisplayName("금액 파싱: 정상")
    void parse_money_ok() {
        assertThat(InputParser.parseMoney(" 8000 ")).isEqualTo(8000);
    }

    @Test
    @DisplayName("금액 파싱: 숫자 아님 → 예외")
    void parse_money_invalid() {
        assertThatThrownBy(() -> InputParser.parseMoney("8k"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자");
    }

    @Test
    @DisplayName("당첨 번호 파싱: 콤마/공백 허용")
    void parse_winning_numbers_ok() {
        List<Integer> nums = InputParser.parseWinningNumbers("1, 2,3 , 4,5,6");
        assertThat(nums).containsExactly(1,2,3,4,5,6);
    }

    @Test
    @DisplayName("당첨 번호 파싱: 숫자 아님 → 예외")
    void parse_winning_numbers_invalid() {
        assertThatThrownBy(() -> InputParser.parseWinningNumbers("1,2,x,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자");
    }

    @Test
    @DisplayName("보너스 번호 파싱: 정상/예외")
    void parse_bonus() {
        assertThat(InputParser.parseBonusNumber(" 7 ")).isEqualTo(7);
        assertThatThrownBy(() -> InputParser.parseBonusNumber("B"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자");
    }
}