package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoTest {

    @Test
    @DisplayName("번호가 6개보다 적으면 예외가 발생해야 한다")
    void shouldThrowException_whenNumbersAreLessThanSix() {
        // given
        List<Integer> values = List.of(1, 2, 3, 4, 5);

        // when & then
        assertThatThrownBy(() -> new Lotto(values))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("번호가 6개보다 많으면 예외가 발생해야 한다")
    void shouldThrowException_whenNumbersAreMoreThanSix() {
        // given
        List<Integer> values = List.of(1, 2, 3, 4, 5, 6, 7);

        // when & then
        assertThatThrownBy(() -> new Lotto(values))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("중복된 번호가 있으면 예외가 발생해야 한다")
    void shouldThrowException_whenNumbersAreDuplicated() {
        // given
        List<Integer> values = List.of(1, 2, 3, 4, 5, 5);

        // when & then
        assertThatThrownBy(() -> new Lotto(values))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 번호는 자동으로 오름차순 정렬되어야 한다")
    void shouldSortNumbersInAscendingOrder() {
        // given
        List<Integer> values = List.of(1, 3, 2, 5, 6, 4);

        // when
        Lotto lotto = new Lotto(values);

        // then
        assertThat(lotto.getNumbers())
                .extracting(LottoNumber::value)
                .containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("번호가 존재하면 contains는 true를 반환해야 한다")
    void shouldReturnTrue_whenNumberExists() {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when
        boolean result = lotto.contains(new LottoNumber(3));

        // then
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("번호가 존재하지 않으면 contains는 false를 반환해야 한다")
    void shouldReturnFalse_whenNumberDoesNotExist() {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when
        boolean result = lotto.contains(new LottoNumber(7));

        // then
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("getMatchCount는 두 로또의 일치한 개수를 정확히 계산해야 한다")
    void shouldReturnCorrectMatchCount_betweenTwoLottos() {
        // given
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(4, 5, 6, 7, 8, 9));

        // when
        int matchCount = lotto1.getMatchCount(lotto2);

        // then
        assertThat(matchCount).isEqualTo(3);
    }
}
