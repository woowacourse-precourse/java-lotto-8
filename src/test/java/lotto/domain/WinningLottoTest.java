package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinningLottoTest {

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외 발생")
    @Test
    void shouldThrowExceptionWhenBonusDuplicated() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외 발생")
    @Test
    void shouldThrowExceptionWhenBonusOutOfRange() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("정상적인 당첨 번호와 보너스 번호 입력 시 객체 생성 성공")
    @Test
    void shouldCreateWinningLottoSuccessfully() {
        assertThatCode(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7))
                .doesNotThrowAnyException();
    }

    @DisplayName("로또 번호와 당첨 번호의 일치 개수를 계산할 수 있다.")
    @Test
    void shouldCountMatchingNumbers() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 10, 11, 12, 13));
        assertThat(winningLotto.countMatch(userLotto)).isEqualTo(2);
    }

    @DisplayName("로또 번호에 보너스 번호가 포함되어 있는지 확인할 수 있다.")
    @Test
    void shouldCheckBonusNumberMatch() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(7, 8, 9, 10, 11, 12));
        assertThat(winningLotto.hasBonusMatch(userLotto)).isTrue();
    }
}
