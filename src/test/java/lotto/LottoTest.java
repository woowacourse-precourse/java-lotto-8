package lotto;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

class LottoTest {

    @Test
    @DisplayName("로또 번호의 개수가 6개를 초과하면 예외가 발생한다.")
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("로또 번호는 6개여야");
    }

    @Test
    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("중복");
    }

    @Test
    @DisplayName("로또 번호가 6개 미만이면 예외가 발생한다.")
    void 로또_번호가_6개_미만이면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("6개");
    }

    @Test
    @DisplayName("로또 번호 중 0 이하의 숫자가 있으면 예외가 발생한다.")
    void 로또_번호에_0이하의_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 2, 3, 4, 5, 6)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("1~45");
    }

    @Test
    @DisplayName("로또 번호 중 45 초과 숫자가 있으면 예외가 발생한다.")
    void 로또_번호에_45초과_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("1~45");
    }

    @Test
    @DisplayName("올바른 6개의 번호로 로또 생성 시 예외가 발생하지 않는다.")
    void 올바른_번호로_로또를_생성하면_정상적으로_생성된다() {
        assertThatCode(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6)))
            .doesNotThrowAnyException();
    }
}