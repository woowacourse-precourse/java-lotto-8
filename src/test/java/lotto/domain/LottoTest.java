package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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

    @Test
    @DisplayName("로또 번호가 범위안에 없을 때 예외 발생")
    void shouldThrowExceptionWhenNumberIsOutOfRange() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class).hasMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");

    }

    @Test
    @DisplayName("문자열 로또로 변환 성공")
    void shouldParseStringToLottoSuccessfully() {
        String numbers = "1,4,9,7,42,23";
        // 정렬된 결과값
        Assertions.assertThat(Lotto.parseToLotto(numbers).getNumbers()).isEqualTo(List.of(1, 4, 7, 9, 23, 42));
    }

    @Test
    @DisplayName("문자열 로또 변환시 숫자가 아닌 값이 포함되어있으면 예외 발생")
    void shouldThrowExceptionWhenInputIsNonNumeric() {
        String numbers = "1,2,a,4,5,6";

        assertThatThrownBy(() -> Lotto.parseToLotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 숫자만 입력해야 합니다.");
    }

    @Test
    @DisplayName("문자열 로또 변환시 빈 값(,,)이 포함되어있으면 예외 발생")
    void shouldThrowExceptionWhenInputIsEmptyPart() {
        String numbers = "1,2,,4,5,6";

        assertThatThrownBy(() -> Lotto.parseToLotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 공백일 수 없습니다.");
    }

    @Test
    @DisplayName("로또가 특정 번호를 포함하고 있으면 true 반환")
    void shouldReturnTrueWhenLottoContainsNumber() {
        Lotto lotto = new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6)));
        int numberToFind = 3;

        Assertions.assertThat(lotto.contains(numberToFind)).isTrue();
    }

    @Test
    @DisplayName("로또가 특정 번호를 포함하지 않으면 false 반환")
    void shouldReturnFalseWhenLottoDoesNotContainNumber() {
        Lotto lotto = new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6)));
        int numberToFind = 40;

        Assertions.assertThat(lotto.contains(numberToFind)).isFalse();
    }

    @Test
    @DisplayName("두 로또의 일치하는 번호 개수를 정확히 반환")
    void shouldReturnCorrectMatchingCount() {
        Lotto lotto = new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6)));
        Lotto otherLotto = new Lotto(new ArrayList<>(List.of(1, 2, 3, 7, 8, 9)));

        Assertions.assertThat(lotto.countMatchingNumbers(otherLotto)).isEqualTo(3);
    }
}
