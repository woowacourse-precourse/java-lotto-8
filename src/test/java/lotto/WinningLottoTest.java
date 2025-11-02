package lotto;

import lotto.domain.Lotto;
import lotto.domain.WinningLotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {

    private final Lotto validWinningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void createWinningLottoByBonusOverRange() {
        assertThatThrownBy(() -> new WinningLotto(validWinningNumbers, 46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void createWinningLottoByBonusDuplicated() {
        assertThatThrownBy(() -> new WinningLotto(validWinningNumbers, 6)) // 6은 당첨 번호에 포함
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    @DisplayName("정상적인 당첨 번호와 보너스 번호로 객체가 생성된다.")
    @Test
    void createWinningLottoSuccess() {
        // when & then
        new WinningLotto(validWinningNumbers, 7);
        // (예외가 발생하지 않으면 성공)
    }
}