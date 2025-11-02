package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumbersTest {

    @DisplayName("유효한 당첨 번호와 보너스 번호로 객체를 생성한다")
    @Test
    void createWinningNumbersWithValidInput() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

        assertThat(winningNumbers.getWinningNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
        assertThat(winningNumbers.getBonusNumber()).isEqualTo(7);
    }

    @DisplayName("당첨 번호와 보너스 번호가 중복되면 예외가 발생한다")
    @Test
    void createWinningNumbersWithDuplicateBonus() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    @DisplayName("당첨 번호와 보너스 번호가 중복되면 예외가 발생한다 - 다양한 케이스")
    @Test
    void createWinningNumbersWithDuplicateBonusVariousCases() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");

        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 3))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    @DisplayName("보너스 번호가 1보다 작으면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {0, -1, -10})
    void createWinningNumbersWithBonusLessThanOne(int invalidBonus) {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), invalidBonus))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호가 45보다 크면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {46, 50, 100})
    void createWinningNumbersWithBonusGreaterThanFortyFive(int invalidBonus) {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), invalidBonus))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("당첨 번호가 6개가 아니면 예외가 발생한다")
    @Test
    void createWinningNumbersWithInvalidSize() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 6개여야 합니다.");
    }

    @DisplayName("로또와 일치하는 개수를 정확히 계산한다")
    @Test
    void countMatches() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 10, 11, 12));

        assertThat(winningNumbers.countMatches(lotto)).isEqualTo(3);
    }

    @DisplayName("로또와 일치하는 번호가 없으면 0을 반환한다")
    @Test
    void countMatchesWithNoMatch() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(10, 11, 12, 13, 14, 15));

        assertThat(winningNumbers.countMatches(lotto)).isEqualTo(0);
    }

    @DisplayName("로또와 모두 일치하면 6을 반환한다")
    @Test
    void countMatchesWithAllMatch() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(winningNumbers.countMatches(lotto)).isEqualTo(6);
    }

    @DisplayName("로또에 보너스 번호가 포함되어 있으면 true를 반환한다")
    @Test
    void matchesBonusTrue() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(7, 8, 9, 10, 11, 12));

        assertThat(winningNumbers.matchesBonus(lotto)).isTrue();
    }

    @DisplayName("로또에 보너스 번호가 포함되어 있지 않으면 false를 반환한다")
    @Test
    void matchesBonusFalse() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(8, 9, 10, 11, 12, 13));

        assertThat(winningNumbers.matchesBonus(lotto)).isFalse();
    }

    @DisplayName("5개 일치하고 보너스가 일치하는 경우를 확인한다")
    @Test
    void fiveMatchesWithBonus() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        assertThat(winningNumbers.countMatches(lotto)).isEqualTo(5);
        assertThat(winningNumbers.matchesBonus(lotto)).isTrue();
    }

    @DisplayName("5개 일치하지만 보너스가 불일치하는 경우를 확인한다")
    @Test
    void fiveMatchesWithoutBonus() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));

        assertThat(winningNumbers.countMatches(lotto)).isEqualTo(5);
        assertThat(winningNumbers.matchesBonus(lotto)).isFalse();
    }

    @DisplayName("경계값 보너스 번호 1로 객체를 생성한다")
    @Test
    void createWinningNumbersWithBonusOne() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(2, 3, 4, 5, 6, 7), 1);

        assertThat(winningNumbers.getBonusNumber()).isEqualTo(1);
    }

    @DisplayName("경계값 보너스 번호 45로 객체를 생성한다")
    @Test
    void createWinningNumbersWithBonusFortyFive() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 45);

        assertThat(winningNumbers.getBonusNumber()).isEqualTo(45);
    }
}
