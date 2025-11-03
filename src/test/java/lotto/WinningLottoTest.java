package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {

    @Test
    @DisplayName("쉼표로 구분된 당첨 번호를 파싱할 수 있다")
    void test_parse_winning_numbers() {
        WinningLotto winningLotto = WinningLotto.parse("1,2,3,4,5,6", 7);
        assertThat(winningLotto.getNumbers().getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("당첨 번호가 6개가 아니면 예외가 발생한다")
    void test_parse_not_six_numbers() {
        assertThatThrownBy(() -> WinningLotto.parse("1,2,3,4,5", 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호는 6개여야 합니다.");
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
    void test_bonus_duplicate_with_winning() {
        assertThatThrownBy(() -> WinningLotto.parse("1,2,3,4,5,6", 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 당첨 번호와 중복되면 안 됩니다.");
    }

    @Test
    @DisplayName("보너스 번호가 1부터 45 사이여야 한다")
    void test_bonus_out_of_range() {
        assertThatThrownBy(() -> WinningLotto.parse("1,2,3,4,5,6", 46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @Test
    @DisplayName("보너스 번호를 저장할 수 있다")
    void test_bonus_number_stored() {
        WinningLotto winningLotto = WinningLotto.parse("1,2,3,4,5,6", 7);
        assertThat(winningLotto.getBonusNumber()).isEqualTo(7);
    }
}