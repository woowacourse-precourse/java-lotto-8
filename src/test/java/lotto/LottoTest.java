package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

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

    @DisplayName("로또 번호에 범위를 벗어난 값이 있음면 예외가 발생한다.")
    @Test
    void 로또_번호에_범위를_벗어난_값_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 49)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("정상생성")
    @Test
    void 정상생성() {
        assertThatNoException().isThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 45)));
    }

    @DisplayName("Lotto.issue()가 유효한 6개의 로또 번호를 생성한다")
    @Test
    void issue_정상_생성() {
        Lotto lotto = Lotto.issue();
        List<Integer> numbers = lotto.getNumbers();

        // 번호가 6개인지 확인
        assertThat(numbers).hasSize(6);

        // 모든 숫자가 1~45 범위 내에 있는지 확인
        assertThat(numbers).allMatch(num -> num >= 1 && num <= 45);

        // 중복이 없는지 확인
        assertThat(numbers).doesNotHaveDuplicates();
    }

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성
}
