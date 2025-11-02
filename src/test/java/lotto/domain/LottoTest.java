package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {

    @DisplayName("유효한 로또 번호로 객체를 생성한다")
    @Test
    void createLottoWithValidNumbers() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("로또 번호의 개수가 6개가 아니면 예외가 발생한다")
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 6개여야 합니다.");
    }

    @DisplayName("로또 번호의 개수가 6개 미만이면 예외가 발생한다")
    @Test
    void createLottoWithLessThanSixNumbers() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 6개여야 합니다.");
    }

    @DisplayName("당첨 번호와 일치하는 개수를 정확히 계산한다")
    @Test
    void countMatches() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> winningNumbers = List.of(1, 2, 3, 7, 8, 9);

        assertThat(lotto.countMatches(winningNumbers)).isEqualTo(3);
    }

    @DisplayName("당첨 번호와 일치하는 번호가 없으면 0을 반환한다")
    @Test
    void countMatchesWithNoMatch() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> winningNumbers = List.of(7, 8, 9, 10, 11, 12);

        assertThat(lotto.countMatches(winningNumbers)).isEqualTo(0);
    }

    @DisplayName("당첨 번호와 모두 일치하면 6을 반환한다")
    @Test
    void countMatchesWithAllMatch() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        assertThat(lotto.countMatches(winningNumbers)).isEqualTo(6);
    }

    @DisplayName("보너스 번호가 포함되어 있으면 true를 반환한다")
    @Test
    void containsBonusTrue() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(lotto.containsBonus(3)).isTrue();
    }

    @DisplayName("보너스 번호가 포함되어 있지 않으면 false를 반환한다")
    @Test
    void containsBonusFalse() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(lotto.containsBonus(7)).isFalse();
    }

    @DisplayName("로또 번호를 오름차순으로 정렬하여 반환한다")
    @Test
    void getNumbersSorted() {
        Lotto lotto = new Lotto(List.of(45, 12, 3, 27, 8, 35));

        assertThat(lotto.getNumbers()).containsExactly(3, 8, 12, 27, 35, 45);
    }

    @DisplayName("이미 정렬된 로또 번호도 정렬된 상태로 반환한다")
    @Test
    void getNumbersAlreadySorted() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }
}
