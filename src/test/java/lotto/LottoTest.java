package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

import java.util.List;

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

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성
    @DisplayName("번호가 1부터 45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void 번호가_1부터_45_범위를_벗어나면_예외() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45");
    }

    @DisplayName("두 로또의 일치개수를 정확히 계산한다.")
    @Test
    void 두_로또의_일치개수를_정확히_계산한다() {
        Lotto l1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto l2 = new Lotto(List.of(4, 5, 6, 7, 8, 9));
        assertThat(l1.countMatch(l2)).isEqualTo(3);
    }

    @DisplayName("번호 포함여부를 확인한다.")
    @Test
    void 번호_포함여부를_확인한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThat(lotto.contains(3)).isTrue();
        assertThat(lotto.contains(10)).isFalse();
    }

    @DisplayName("보너스번호 범위검증 정상작동을 확인한다.")
    @Test
    void 보너스번호_범위검증_정상작동() {
        assertThatThrownBy(() -> Lotto.validateNumberRange(50))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
