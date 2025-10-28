package lotto;

import lotto.domain.lotto.Lotto;
import lotto.interfaces.adapter.outbound.ErrorMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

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

    @DisplayName("해당 하는 번호가 있는지 확인한다")
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5, 6})
    void 당첨_번호가_있을경우(int n) {
        Lotto lotto = createLotto(1, 2, 3, 4, 5, 6);
        assertThat(lotto.contains(n)).isTrue();
    }

    @DisplayName("해당 하는 번호가 없는지 확인한다")
    @ParameterizedTest
    @ValueSource(ints = {7, 8, 9, 11, 12, 13})
    void 당첨_번호가_없을경우(int n) {
        Lotto lotto = createLotto(1, 2, 3, 4, 5, 6);
        assertThat(lotto.contains(n)).isFalse();
    }

    @DisplayName("중복된 번호가 있을경우 예외 처리")
    @Test
    void 중복된_번호가_있을경우() {
        assertThatThrownBy(() -> createLotto(1, 2, 3, 3, 5, 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.LOTTO_NUMBERS_DUPLICATE_MESSAGE.formatObject());
    }

    private Lotto createLotto(int... args) {
        return Arrays.stream(args)
                .boxed()
                .collect(Collectors.collectingAndThen(Collectors.toList(), Lotto::new));
    }
}
