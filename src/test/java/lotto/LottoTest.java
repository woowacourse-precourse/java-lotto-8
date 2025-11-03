package lotto;

import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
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

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성

    @Test
    @DisplayName("로또 번호가 null이면 예외가 발생한다")
    void 로또_번호가_null이면_예외() {
        assertThatThrownBy(() -> new Lotto(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    @DisplayName("로또 번호의 개수가 6개가 아니면(작거나 크면) 예외가 발생한다")
    void 로또_번호_개수_검증() {
        // 5개 (부족)
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");

        // 7개 (초과)
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다")
    void 로또_번호_중복_예외() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @ParameterizedTest(name = "범위 밖 번호 {0} 포함 시 예외")
    @ValueSource(ints = {0, 46, -1, 100})
    @DisplayName("로또 번호는 1~45 범위를 벗어나면 예외가 발생한다")
    void 로또_번호_범위_예외(int outOfRange) {
        // [outOfRange, 2, 3, 4, 5, 6] 형태로 리스트 구성
        List<Integer> nums = new ArrayList<>(List.of(2, 3, 4, 5, 6));
        nums.add(0, outOfRange);
        assertThatThrownBy(() -> new Lotto(nums))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    @DisplayName("유효한 번호로 생성되면 내부 번호는 오름차순으로 정렬되어 저장된다")
    void 생성시_오름차순_정렬() {
        Lotto lotto = new Lotto(List.of(6, 1, 5, 3, 2, 4));
        assertThat(lotto.numbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("numbers()는 불변 컬렉션을 반환한다")
    void numbers_불변성() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> view = lotto.numbers();

        assertThatThrownBy(() -> view.add(7))
                .isInstanceOf(UnsupportedOperationException.class);
        assertThatThrownBy(() -> view.remove(0))
                .isInstanceOf(UnsupportedOperationException.class);
        assertThatThrownBy(() -> view.set(0, 9))
                .isInstanceOf(UnsupportedOperationException.class);

        // 원본은 그대로
        assertThat(lotto.numbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("countMatch는 당첨 번호 집합과의 교집합 개수를 정확히 센다")
    void countMatch_검증() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 10, 20, 30));
        var winning = java.util.Set.of(1, 2, 99, 100, 20, 40); // 일치: 1,2,20 → 3개
        assertThat(lotto.countMatch(winning)).isEqualTo(3);
    }

    @Test
    @DisplayName("contains는 로또 번호 포함 여부를 반환한다")
    void contains_검증() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThat(lotto.contains(4)).isTrue();
        assertThat(lotto.contains(7)).isFalse();
    }
}
