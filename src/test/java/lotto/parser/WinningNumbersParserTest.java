package lotto.parser;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.ThrowableAssert.catchThrowable;

import java.util.List;
import org.junit.jupiter.api.Test;

public class WinningNumbersParserTest {
    @Test
    void 빈_문자열_예외_테스트() {
        String input = "  ";

        Throwable thrown = catchThrowable(() -> WinningNumbersParser.parse(input));
        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
        assertThat(thrown.getMessage()).contains("당첨 번호를 입력해 주세요");
    }

    @Test
    void 숫자_개수_예외_테스트() {
        String input = "1,2,3,4,5";

        Throwable thrown = catchThrowable(() -> WinningNumbersParser.parse(input));
        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
        assertThat(thrown.getMessage()).contains("6개의 숫자여야 합니다");
    }

    @Test
    void 숫자_아닌_값_예외_테스트() {
        String input = "1,2,3,4,5,a";

        Throwable thrown = catchThrowable(() -> WinningNumbersParser.parse(input));
        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
        assertThat(thrown.getMessage()).contains("정수만 입력 가능합니다");
    }

    @Test
    void 숫자_범위_예외_테스트() {
        String input = "1,2,3,4,5,46";

        Throwable thrown = catchThrowable(() -> WinningNumbersParser.parse(input));
        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
        assertThat(thrown.getMessage()).contains("1부터 45 사이의 숫자여야 합니다");
    }

    @Test
    void 중복_예외_테스트() {
        String input = "1,2,3,4,5,5";

        Throwable thrown = catchThrowable(() -> WinningNumbersParser.parse(input));
        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
        assertThat(thrown.getMessage()).contains("중복된 숫자가 있습니다");
    }

    @Test
    void 정상_입력_테스트() {
        String input = "1, 2, 3, 4, 5, 6";

        List<Integer> result = WinningNumbersParser.parse(input);

        assertThat(result.size()).isEqualTo(6);
        assertThat(result.get(0)).isEqualTo(1);
        assertThat(result.get(5)).isEqualTo(6);
    }
}
