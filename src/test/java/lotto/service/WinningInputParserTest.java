package lotto.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinningInputParserTest {

    @DisplayName("당첨 번호는 쉼표(,)로 구분된 6개의 숫자여야 한다")
    @Test
    void 당첨번호_형식_6개_검증() {
        assertThatThrownBy(() -> WinningInputParser.parseWinning("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> WinningInputParser.parseWinning("1,2,3,4,5,6,7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호는 1~45 범위를 벗어나거나 중복되면 예외")
    @Test
    void 당첨번호_범위_중복_검증() {
        assertThatThrownBy(() -> WinningInputParser.parseWinning("0,2,3,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> WinningInputParser.parseWinning("1,2,3,4,5,46"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> WinningInputParser.parseWinning("1,1,3,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("정상 당첨 번호는 정수 리스트로 반환한다(공백 허용)")
    @Test
    void 당첨번호_정상_파싱() {
        List<Integer> nums = WinningInputParser.parseWinning(" 1, 2,3 ,4,5 , 6 ");
        assertThat(nums).containsExactlyInAnyOrder(1,2,3,4,5,6);
    }

    @DisplayName("보너스 번호는 1개 정수이며 1~45 범위, 당첨 번호와 중복 금지")
    @Test
    void 보너스번호_검증() {
        List<Integer> winning = List.of(1,2,3,4,5,6);
        assertThat(WinningInputParser.parseBonus("7", winning)).isEqualTo(7);

        assertThatThrownBy(() -> WinningInputParser.parseBonus("0", winning))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> WinningInputParser.parseBonus("46", winning))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> WinningInputParser.parseBonus("5", winning)) // 중복
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("숫자가 아닌 입력은 예외")
    @Test
    void 숫자아닌_입력_예외() {
        assertThatThrownBy(() -> WinningInputParser.parseWinning("a,b,c,d,e,f"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> WinningInputParser.parseBonus("x", List.of(1,2,3,4,5,6)))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
