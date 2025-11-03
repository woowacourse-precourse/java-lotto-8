package lotto;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoTest {

    private final Lotto lotto = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6));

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
    @DisplayName("matchCount()는 당첨 번호와의 일치 개수를 반환한다")
    void matchCount() {
        List<Integer> winning = Arrays.asList(2, 4, 6, 8, 10, 12);
        assertThat(lotto.matchCount(winning)).isEqualTo(3);
    }

    @Test
    @DisplayName("contains()는 번호 포함 여부를 반환한다")
    void containsNumber() {
        assertThat(lotto.contains(3)).isTrue();
        assertThat(lotto.contains(9)).isFalse();
    }

    @Test
    @DisplayName("6개의 번호로 생성 시 예외가 발생하지 않는다")
    void createValidLotto() {
        assertThatCode(() ->
            new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6))
        ).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("6개 미만 번호로 생성 시 예외 발생")
    void createLottoWithLessThanSixNumbers() {
        assertThatThrownBy(() ->
            new Lotto(Arrays.asList(1, 2, 3, 4, 5))
        ).isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("6개");
    }

    @Test
    @DisplayName("6개 초과 번호로 생성 시 예외 발생")
    void createLottoWithMoreThanSixNumbers() {
        assertThatThrownBy(() ->
            new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6, 7))
        ).isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("6개");
    }

    @Test
    @DisplayName("중복된 번호로 생성 시 예외 발생")
    void createLottoWithDuplicateNumbers() {
        assertThatThrownBy(() ->
            new Lotto(Arrays.asList(1, 1, 2, 3, 4, 5))
        ).isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("중복");
    }


}
