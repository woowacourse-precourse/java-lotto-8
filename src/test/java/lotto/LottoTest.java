package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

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
    @Test
    void 로또_번호가_범위를_벗어나면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("유효한 범위");
    }

    @DisplayName("로또 번호가 정상일 경우 예외가 발생하지 않는다.")
    @Test
    void 로또_번호가_정상일경우_예외가_발생하지_않는다() {
        assertThatCode(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6)))
                .doesNotThrowAnyException();
    }

    @DisplayName("당첨 번호와 일치하는 개수를 정확히 계산한다.")
    @Test
    void 로또_당첨번호와_일치하는_개수를_정확히_계산한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int matchCount = lotto.countMatchingNumbers(List.of(1, 2, 3, 10, 11, 12));
        assertThat(matchCount).isEqualTo(3);
    }

    @DisplayName("보너스 번호가 일치하면 true를 반환한다.")
    @Test
    void 보너스_번호가_일치하면_true를_반환한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThat(lotto.matchBonusNumber(6)).isTrue();
    }

    @DisplayName("보너스 번호가 일치하지 않으면 false를 반환한다.")
    @Test
    void 보너스_번호가_일치하지_않으면_false를_반환한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThat(lotto.matchBonusNumber(7)).isFalse();
    }

}
