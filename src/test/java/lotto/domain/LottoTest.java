package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.common.exception.LottoException;
import org.junit.jupiter.api.Test;

class LottoTest {

    @Test
    void 로또_번호_객체_생성() {
        // given
        final List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // when
        final Lotto lotto = new Lotto(numbers);

        // then
        assertThat(lotto.getNumbers().getFirst()).isEqualTo(new LottoNumber(1));
        assertThat(lotto.getNumbers().getLast()).isEqualTo(new LottoNumber(6));
    }

    @Test
    void 예외_로또_번호_갯수가_올바르지_않은_경우() {
        // given
        final List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7);

        // then
        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(LottoException.class)
                .hasMessageContaining("로또 번호 갯수가 올바르지 않습니다.");
    }

    @Test
    void 예외_로또_번호가_중복되는_경우() {
        // given
        final List<Integer> numbers = List.of(1, 2, 3, 4, 5, 5);

        // then
        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(LottoException.class)
                .hasMessageContaining("로또 번호가 중복될 수 없습니다.");
    }
}
