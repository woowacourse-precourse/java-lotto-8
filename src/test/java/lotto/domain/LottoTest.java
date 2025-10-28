package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.common.exception.LottoException;
import org.junit.jupiter.api.DisplayName;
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
    void 로또_번호의_개수가_6개가_아닐_예외가_발생한다() {
        // given
        final List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7);

        // then
        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(LottoException.class)
                .hasMessageContaining("로또 번호 갯수가 올바르지 않습니다.");
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        // given
        final List<Integer> numbers = List.of(1, 2, 3, 4, 5, 5);

        // then
        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(LottoException.class)
                .hasMessageContaining("로또 번호가 중복될 수 없습니다.");
    }
}
