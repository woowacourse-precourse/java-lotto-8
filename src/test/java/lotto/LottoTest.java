package lotto;

import lotto.model.Lotto;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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
    @Test
    @DisplayName("로또는 생성 될 때 정렬을 보장한다")
    void sortCreateTest() {
        List<Integer> numbers = List.of(6, 5, 4, 3, 2, 1);
        Lotto lotto = new Lotto(numbers);
        Assertions.assertThat(lotto.getNumbers()).contains(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("특정 번호가 로또에 포함되어있는지 확인한다.")
    void containsNumberTest() {
        List<Integer> numbers = List.of(6, 5, 4, 3, 2, 1);
        Lotto lotto = new Lotto(numbers);
        Assertions.assertThat(lotto.containsNumber(3)).isEqualTo(true);
    }
}
