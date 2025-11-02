package lotto.domain.ticket;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoTest {

    @Test
    @DisplayName("로또 번호가 6개가 아니면 예외 발생")
    void lottoInvalidSize() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .withMessageContaining("6개");
    }

    @Test
    @DisplayName("로또 번호가 중복되면 예외 발생")
    void lottoDuplicateNumbers() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Lotto(List.of(1, 2, 3, 3, 4, 5)))
                .withMessageContaining("중복");
    }

    @Test
    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외 발생")
    void lottoNumberOutOfRange() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Lotto(List.of(0, 2, 3, 4, 5, 6)))
                .withMessageContaining("1부터 45");
    }

    @Test
    @DisplayName("정상적인 로또는 예외 없이 생성된다")
    void lottoValid() {
        assertThatNoException()
                .isThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6)));
    }

    @Test
    void 생성시_오름차순정렬을_보장한다() {
        Lotto lotto = new Lotto(Arrays.asList(43, 8, 21, 23, 42, 41));
        assertThat(lotto.getNumbers()).containsExactly(8, 21, 23, 41, 42, 43);
        assertThat(lotto.toString()).isEqualTo("[8, 21, 23, 41, 42, 43]");
    }
}
