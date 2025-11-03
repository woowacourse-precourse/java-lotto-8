package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputParserTest {
    private InputParser parser;

    @BeforeEach
    void setUp() {
        parser = new InputParser();
    }

    @Test
    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다")
    void parsePurchaseAmount_notDivisibleBy1000_throwsException() {
        assertThatThrownBy(() -> parser.parsePurchaseAmount("1500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }

    @Test
    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다")
    void parsePurchaseAmount_notNumber_throwsException() {
        assertThatThrownBy(() -> parser.parsePurchaseAmount("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 숫자를 입력해야 합니다.");
    }

    @Test
    @DisplayName("구입 금액이 정상적이면 금액을 반환한다")
    void parsePurchaseAmount_valid_returnsAmount() {
        int amount = parser.parsePurchaseAmount("8000");
        assertThat(amount).isEqualTo(8000);
    }

    @Test
    @DisplayName("당첨 번호가 숫자가 아니면 예외가 발생한다")
    void parseNumbers_notNumber_throwsException() {
        assertThatThrownBy(() -> parser.parseNumbers("1,2,3,4,5,a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 숫자를 입력해야 합니다.");
    }

    @Test
    @DisplayName("당첨 번호가 정상적으로 파싱되어 번호 목록을 반환한다")
    void parseNumbers_valid_returnsNumbers() {
        List<Integer> numbers = parser.parseNumbers("1,2,3,4,5,6");
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("보너스 번호가 숫자가 아니면 예외가 발생한다")
    void parseBonusNumber_notNumber_throwsException() {
        assertThatThrownBy(() -> parser.parseBonusNumber("a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 숫자를 입력해야 합니다.");
    }

    @Test
    @DisplayName("보너스 번호가 정상적으로 파싱되어 번호를 반환한다")
    void parseBonusNumber_valid_returnsNumber() {
        int bonusNumber = parser.parseBonusNumber("7");
        assertThat(bonusNumber).isEqualTo(7);
    }
}
