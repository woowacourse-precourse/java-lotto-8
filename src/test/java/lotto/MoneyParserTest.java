package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.model.Money;
import lotto.util.MoneyParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class MoneyParserTest {
    @DisplayName("숫자 문자열을 Money로 파싱한다")
    @Test
    void parse_valid() {
        Money money = MoneyParser.parse("5000");
        assertThat(money.tickets()).isEqualTo(5);
    }

    @DisplayName("공백과 콤마를 허용한다")
    @Test
    void parse_with_spaces_and_commas() {
        Money money = MoneyParser.parse("  12,000  ");
        assertThat(money.tickets()).isEqualTo(12);
    }

    @DisplayName("숫자 형식이 아니면 NumberFormatException을 던진다")
    @Test
    void parse_invalid_format() {
        assertThatThrownBy(() -> MoneyParser.parse("5,00a"))
                .isInstanceOf(NumberFormatException.class);
    }

    @DisplayName("null이나 빈 문자열 입력 시 IllegalArgumentException을 던진다")
    @Test
    void parse_null_or_empty() {
        assertThatThrownBy(() -> MoneyParser.parse(null))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> MoneyParser.parse("   "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("0 이하 및 단위 위반은 Money에서 검증한다")
    @Test
    void validation_is_delegated_to_money() {
        assertThatThrownBy(() -> MoneyParser.parse("0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> MoneyParser.parse("1500"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
