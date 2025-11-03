package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningLottoTest {
    @DisplayName("당첨 번호 리스트와 보너스 번호를 가지고 당첨 로또 클래스를 만들 수 있다.")
    @Test
    void 당첨_로또_클래스_테스트() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        WinningLotto winningLotto = new WinningLotto(numbers, bonusNumber);

        assertThat(winningLotto.getNumbers().get(0)).isEqualTo(1);
        assertThat(winningLotto.getBonusNumber()).isEqualTo(7);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호_중복_예외_테스트() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 5), 8))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 당첨 로또 번호에 이미 존재하면 예외가 발생한다.")
    @Test
    void 보너스_로또_당첨_로또_이미_존재_예외_테스트() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 3))
                .isInstanceOf(IllegalArgumentException.class);
    }
}