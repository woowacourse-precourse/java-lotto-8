package lotto.domain;

import static lotto.global.ValidateMessage.INVALID_DUPLICATE_NUMBER;
import static lotto.global.ValidateMessage.INVALID_NUMBER_RANGE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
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

    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void validateNumberRange() throws Exception {
        // expect
        assertThatThrownBy(() -> new Lotto(List.of(1, 56, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(INVALID_NUMBER_RANGE.toString());
    }

    @DisplayName("로또 번호가 중복되면 예외가 발생한다.")
    @Test
    void validateDuplicates() throws Exception {
        // expect
        assertThatThrownBy(() -> new Lotto(List.of(1, 1, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(INVALID_DUPLICATE_NUMBER.toString());
    }

    @DisplayName("다른 로또에 번호가 같으면 일치하는 개수를 반환한다.")
    @Test
    void matchCount() throws Exception {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto otherLotto = new Lotto(List.of(4, 5, 6, 7, 8, 9));

        // when
        int matchCount = lotto.matchCount(otherLotto);

        // then
        assertThat(matchCount).isEqualTo(3);
    }

}
