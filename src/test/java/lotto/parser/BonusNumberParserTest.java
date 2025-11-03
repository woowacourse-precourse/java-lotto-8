package lotto.parser;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.ThrowableAssert.catchThrowable;

import java.util.List;
import org.junit.jupiter.api.Test;

class BonusNumberParserTest {

    @Test
    void 정상_입력_테스트() {
        String input = "7";
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);

        int bonus = BonusNumberParser.parse(input, winning);

        assertThat(bonus).isEqualTo(7);
    }

    @Test
    void 공백_입력_예외_테스트() {
        String input = "   ";
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);

        Throwable thrown = catchThrowable(() -> BonusNumberParser.parse(input, winning));
        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
        assertThat(thrown.getMessage()).contains("보너스 번호를 입력해 주세요");
    }

    @Test
    void 숫자_아닌_입력_예외_테스트() {
        String input = "abc";
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);

        Throwable thrown = catchThrowable(() -> BonusNumberParser.parse(input, winning));
        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
        assertThat(thrown.getMessage()).contains("정수만 입력 가능합니다");
    }

    @Test
    void 숫자_범위_예외_테스트() {
        String input = "46";
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);

        Throwable thrown = catchThrowable(() -> BonusNumberParser.parse(input, winning));
        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
        assertThat(thrown.getMessage()).contains("1부터 45 사이의 숫자여야 합니다");
    }

    @Test
    void 중복_입력_예외_테스트() {
        String input = "3";
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);

        Throwable thrown = catchThrowable(() -> BonusNumberParser.parse(input, winning));
        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
        assertThat(thrown.getMessage()).contains("보너스 번호는 당첨 번호와 중복될 수 없습니다");
    }
}
