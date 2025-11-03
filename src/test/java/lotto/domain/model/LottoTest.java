package lotto.domain.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.util.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


class LottoTest {

    @DisplayName("로또 번호 개수가 6개가 아니면 예외 발생")
    @Test
    void createLotto_invalidSize() {
        List<Integer> invalid = List.of(1, 2, 3, 4, 5);

        assertThatThrownBy(() -> new Lotto(invalid))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_LOTTO_NUMBER_COUNT.getMessage());
    }

    @DisplayName("로또 번호에 null이 들어오면 예외 발생")
    @Test
    void createLotto_nullInput() {
        assertThatThrownBy(() -> new Lotto(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_LOTTO_NUMBER_COUNT.getMessage());
    }

    @DisplayName("로또 번호가 범위(1~45)를 벗어나면 예외 발생")
    @Test
    void createLotto_outOfRange() {
        List<Integer> invalid = List.of(0, 2, 3, 4, 5, 6);

        assertThatThrownBy(() -> new Lotto(invalid))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_LOTTO_NUMBER_OUT_OF_RANGE.getMessage());
    }

    @DisplayName("로또 번호에 중복이 있으면 예외 발생")
    @Test
    void createLotto_duplicateNumbers() {
        List<Integer> invalid = List.of(1, 2, 2, 3, 4, 5);

        assertThatThrownBy(() -> new Lotto(invalid))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.DUPLICATE_LOTTO_NUMBER.getMessage());
    }

    @DisplayName("contains() 메서드는 특정 숫자가 포함되어 있는지 반환한다")
    @Test
    void containsNumber() {
        Lotto lotto = new Lotto(List.of(10, 20, 30, 40, 41, 42));

        assertThat(lotto.contains(10)).isTrue();
        assertThat(lotto.contains(25)).isFalse();
    }

    @DisplayName("Lotto는 내부 숫자를 오름차순으로 정렬하여 저장한다")
    @Test
    void lottoNumbers_sorted() {
        Lotto lotto = new Lotto(List.of(6, 1, 3, 5, 4, 2));

        assertThat(lotto.getNumbers())
                .containsExactly(1, 2, 3, 4, 5, 6);
    }
}
