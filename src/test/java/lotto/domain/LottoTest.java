package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoTest {

    @DisplayName("번호 개수가 6개가 아니라면 예외가 발생한다")
    @Test
    void 번호_개수_6개_아니면_예외() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("중복 번호가 존재하면 예외가 발생한다")
    @Test
    void 중복_번호_예외() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("모든 번호는 1~45 범위를 벗어나면 예외가 발생한다")
    @Test
    void 범위_벗어나면_예외() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("내부 보관은 오름차순 정렬이어야 한다")
    @Test
    void 내부_정렬_보관() {
        Lotto lotto = new Lotto(List.of(8, 1, 42, 31, 11, 41));
        assertThat(lotto.getNumbers())
                .containsExactly(1, 8, 11, 31, 41, 42);
    }

    @DisplayName("번호 리스트는 외부에서 수정할 수 없어야 한다(불변)")
    @Test
    void 번호_리스트_불변() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThatThrownBy(() -> lotto.getNumbers().add(7))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
