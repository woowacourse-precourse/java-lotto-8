package lotto;

import static lotto.LottoConstants.LOTTO_MAX_NUMBER;
import static lotto.LottoConstants.LOTTO_MIN_NUMBER;
import static lotto.LottoConstants.LOTTO_NUMBER_COUNT;
import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

public class RoundTest {

    @Test
    void 당첨_번호의_개수가_최대_개수를_넘으면_예외가_발생한다() {
        assertThatThrownBy(() -> Round.makeRound(List.of(1, 2, 3, 4, 5, 6, 7), 8))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(String.format("[ERROR] 당첨 번호는 %d개여야 합니다.", LOTTO_NUMBER_COUNT));
    }

    @Test
    void 당첨_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> Round.makeRound(List.of(1, 2, 3, 4, 5, 5), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호는 중복될 수 없습니다.");
    }

    @Test
    void 당첨_번호가_최대_번호보다_크면_예외가_발생한다() {
        assertThatThrownBy(() -> Round.makeRound(List.of(1, 2, 3, 4, 5, LOTTO_MAX_NUMBER + 1), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(String.format(
                        "[ERROR] 당첨 번호는 %d부터 %d 사이의 숫자여야 합니다.", LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER));
    }

    @Test
    void 당첨_번호가_최소_번호보다_작으면_예외가_발생한다() {
        assertThatThrownBy(() -> Round.makeRound(List.of(LOTTO_MIN_NUMBER - 1, 2, 3, 4, 5, 6), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(String.format(
                        "[ERROR] 당첨 번호는 %d부터 %d 사이의 숫자여야 합니다.", LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER));
    }

    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        assertThatThrownBy(() -> Round.makeRound(List.of(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    @Test
    void 보너스_번호가_최대_번호보다_크면_예외가_발생한다() {
        assertThatThrownBy(() -> Round.makeRound(List.of(1, 2, 3, 4, 5, 6), LOTTO_MAX_NUMBER + 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(String.format(
                        "[ERROR] 보너스 번호는 %d부터 %d 사이의 숫자여야 합니다.", LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER));
    }

    @Test
    void 보너스_번호가_최소_번호보다_작으면_예외가_발생한다() {
        assertThatThrownBy(() -> Round.makeRound(List.of(1, 2, 3, 4, 5, 6), LOTTO_MIN_NUMBER - 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(String.format(
                        "[ERROR] 보너스 번호는 %d부터 %d 사이의 숫자여야 합니다.", LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER));
    }

    @Test
    void 문자열로도_로또_회차를_만들_수_있다() {
        assertThatNoException().isThrownBy(() -> Round.makeRound("1,2,3,4,5,6", "8"));
    }

    @Test
    void 문자열로_회차_생성_시_당첨_번호_입력이_올바르지_않으면_예외가_발생한다() {
        assertThatThrownBy(() -> Round.makeRound("1,2,3,4,5,a", "7"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 올바르지 않은 당첨 번호 또는 보너스 번호 입력입니다.");
    }

    @Test
    void 문자열로_회차_생성_시_보너스_번호_입력이_올바르지_않으면_예외가_발생한다() {
        assertThatThrownBy(() -> Round.makeRound("1,2,3,4,5,6", "a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 올바르지 않은 당첨 번호 또는 보너스 번호 입력입니다.");
    }


}
