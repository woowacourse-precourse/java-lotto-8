package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoTest {

    @DisplayName("로또 번호의 개수가 6개가 아니면 예외가 발생한다.")
    @Test
    void createLottoByOverSize() {
        assertThatThrownBy(() -> new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7))))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(Lotto.ERROR_INVALID_SIZE);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void createLottoByDuplicatedNumber() {
        assertThatThrownBy(() -> new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 5))))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(Lotto.ERROR_DUPLICATE);
    }

    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외가 발생한다. (1 미만)")
    @Test
    void createLottoByUnderRange() {
        assertThatThrownBy(() -> new Lotto(new ArrayList<>(List.of(0, 1, 2, 3, 4, 5))))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(Lotto.ERROR_INVALID_RANGE);
    }

    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외가 발생한다. (45 초과)")
    @Test
    void createLottoByOverRange() {
        assertThatThrownBy(() -> new Lotto(new ArrayList<>(List.of(46, 1, 2, 3, 4, 5))))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(Lotto.ERROR_INVALID_RANGE);
    }

    @DisplayName("Lotto.contains()가 숫자를 올바르게 포함하는지 확인한다.")
    @Test
    void containsNumber() {
        Lotto lotto = new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6)));
        assertThat(lotto.contains(3)).isTrue();
        assertThat(lotto.contains(7)).isFalse();
    }

    @DisplayName("Lotto.countMatchingNumbers()가 일치하는 숫자 개수를 올바르게 반환한다.")
    @Test
    void countMatchingNumbers() {
        Lotto userLotto = new Lotto(new ArrayList<>(List.of(1, 2, 3, 10, 11, 12)));
        Lotto winningLotto = new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6)));

        assertThat(userLotto.countMatchingNumbers(winningLotto)).isEqualTo(3);
    }
}