package lotto.util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ParserTest {

    Parser parser = new Parser();

    @Test
    void 입력_금액_파싱_테스트() {
        assertSimpleTest(() -> {
            long money = parser.parseMoney("1000");
            assertThat(money).isEqualTo(1000L);
        });
    }

    @Test
    void 로또_번호_파싱_테스트() {
        assertSimpleTest(() -> {
            List<Integer> numbers = parser.parseNumbers(List.of("1", "2", "3", "4", "5", "6"));
            assertThat(numbers).isEqualTo(List.of(1, 2, 3, 4, 5, 6));
        });
    }

    @Test
    void 잘못된_숫자_입력_테스트1() {
        assertThatThrownBy(() -> parser.parseMoney("1000원"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 잘못된_숫자_입력_테스트2() {
        assertThatThrownBy(() -> parser.parseNumbers(List.of("1", "2", "3", "4", "5", "a")))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
