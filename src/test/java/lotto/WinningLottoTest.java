package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatCode;

class WinningLottoTest {

    @DisplayName("당첨로또 번호 객체를 생성할 수 있다.")
    @Test
    void 당첨로또_번호_객체를_생성할_수_있다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 8;
        assertThatCode(() -> new WinningLotto(lotto, bonusNumber))
                .doesNotThrowAnyException();
    }

    @DisplayName("당첨번호와 보너스번호는 중복될 수 없다.")
    @Test
    void 당첨번호와_보너스번호는_중복될_수_없다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 6;
        assertThatThrownBy(() -> new WinningLotto(lotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 1부터 45 범위를 벗어나면 예외가 발생한다")
    @Test
    void 보너스_번호가_범위를_벗어나면_예외가_발생한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThatThrownBy(() -> new WinningLotto(lotto, 0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new WinningLotto(lotto, 46))
                .isInstanceOf(IllegalArgumentException.class);
    }
}