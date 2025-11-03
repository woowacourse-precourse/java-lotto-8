package lotto;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.model.Lotto;
import lotto.model.WinLotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class WinLottoTest {
    private static Lotto lottoOf(Integer... nums) {
        return new Lotto(List.of(nums));
    }

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다 (하한/상한)")
    @Test
    void 보너스_번호_범위_벗어나면_예외() {
        Lotto win = lottoOf(1, 2, 3, 4, 5, 6);

        assertThatThrownBy(() -> new WinLotto(win, 0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new WinLotto(win, 46))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
    @Test
    void 보너스_번호_당첨번호와_중복이면_예외() {
        Lotto win = lottoOf(1, 2, 3, 4, 5, 7); // 7 포함

        assertThatThrownBy(() -> new WinLotto(win, 7))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
