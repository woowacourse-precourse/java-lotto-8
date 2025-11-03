package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoTest {

    @Test
    @DisplayName("로또는 숫자 6개가 아니면 예외를 던진다")
    void sizeMustBeSix() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    @DisplayName("각 숫자는 1~45 범위를 벗어나면 예외")
    void numbersMustBeInRange() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    @DisplayName("숫자에 중복이 있으면 예외")
    void numbersMustBeUnique() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    @DisplayName("내부 숫자는 오름차순으로 보관된다")
    void numbersAreStoredAsSorted() {
        Lotto lotto = new Lotto(List.of(45, 1, 10, 3, 7, 30));
        assertThat(lotto.getNumbers()).containsExactly(1, 3, 7, 10, 30, 45);
        // 불변 리스트 확인
        assertThatThrownBy(() -> lotto.getNumbers().add(99))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
