package lotto.domain;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningLottoTest {

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void createWithDuplicateBonusNumber() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 6; // 중복

        // when & then
        assertThatThrownBy(() -> new WinningLotto(numbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }
    
    @DisplayName("당첨 번호 자체가 유효하지 않으면(Lotto 생성 실패) 예외가 발생한다.")
    @Test
    void createWithInvalidLottoNumbers() {
        // given
        List<Integer> invalidNumbers = List.of(1, 2, 3, 4, 5, 5); // 6개가 아님
        int bonusNumber = 7;

        // when & then
        // Lotto 클래스의 예외가 그대로 전달되어야 함
        assertThatThrownBy(() -> new WinningLotto(invalidNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호에 중복된 숫자가 있습니다.");
    }

    @DisplayName("보너스 번호가 1 미만이면 예외가 발생한다.")
    @Test
    void createWithUnderRangeBonusNumber() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 0; // 범위 밖

        // when & then
        assertThatThrownBy(() -> new WinningLotto(numbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호가 45 초과이면 예외가 발생한다.")
    @Test
    void createWithOverRangeBonusNumber() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 46; // 범위 밖

        // when & then
        assertThatThrownBy(() -> new WinningLotto(numbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }
}