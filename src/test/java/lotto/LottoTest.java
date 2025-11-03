package lotto;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.List;

class LottoTest {

    @Test
    void WrongQuantityNumbersOfLotto_Test() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        assertThatThrownBy(() -> new Lotto(numbers))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("로또 번호는 6개여야 합니다");
    }

    @Test
    void DuplicateLotto_Test() {
        List<Integer> numbers = List.of(1, 2, 3, 3, 4, 5);

        assertThatThrownBy(() -> new Lotto(numbers))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("중복된 숫자는 허용되지 않습니다");
    }

    @Test
    void WrongRangeOfLotto_Test() {
        List<Integer> numbers = List.of(0, 2, 3, 4, 5, 6);

        assertThatThrownBy(() -> new Lotto(numbers))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("로또 번호는 1부터 45 사이여야 합니다");
    }

    @Test
    void SuccessLotto_Test() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        Lotto lotto = new Lotto(numbers);

        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }
}
