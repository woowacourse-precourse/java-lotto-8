package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {0, 46, 50, -1})
    void 로또_번호_범위_검증(int invalidNumber) {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, invalidNumber)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또 번호가 6개 미만이면 예외가 발생한다.")
    @Test
    void 로또_번호_개수_부족() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호와 일치하는 개수를 정확히 계산한다.")
    @Test
    void 일치_개수_계산() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int matchCount = lotto.countMatches(List.of(1, 2, 3, 7, 8, 9));

        assertThat(matchCount).isEqualTo(3);
    }

    @DisplayName("보너스 번호 포함 여부를 정확히 확인한다.")
    @Test
    void 보너스_번호_확인() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(lotto.containsBonus(3)).isTrue();
        assertThat(lotto.containsBonus(7)).isFalse();
    }

    @DisplayName("로또 번호가 오름차순으로 정렬된다.")
    @Test
    void 로또_번호_정렬() {
        Lotto lotto = new Lotto(List.of(6, 2, 4, 1, 5, 3));
        List<Integer> sorted = lotto.getSortedNumbers();

        assertThat(sorted).containsExactly(1, 2, 3, 4, 5, 6);
    }

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성
}
