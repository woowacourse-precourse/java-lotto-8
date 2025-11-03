package lotto.parser;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.model.Money;
import org.junit.jupiter.api.Test;

class MoneyParserTest {

    @Test
    void 정상_입력_시_Money_객체_생성_테스트() {
        String input = "8000";
        Money money = MoneyParser.parse(input);
        assertThat(money).isNotNull();
    }

    @Test
    void 천원_단위_입력_테스트() {
        String input = "2500";

        assertThatThrownBy(() -> MoneyParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1,000원 단위여야 합니다");
    }

    @Test
    void 문자_입력_예외_테스트() {
        String input = "abcd";

        assertThatThrownBy(() -> MoneyParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("정수만 입력 가능합니다");
    }

    @Test
    void 빈_문자열_예외_테스트() {
        String input = "   ";

        assertThatThrownBy(() -> MoneyParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("구입 금액을 입력해 주세요");
    }
}