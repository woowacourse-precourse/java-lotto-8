package lotto.domain;

import lotto.constants.ErrorMessage;
import lotto.constants.LottoConfig;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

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

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성

    @Test
    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외가 발생한다. (46)")
    void createLottoWithNumberOverRange() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 46);

        // when & then
        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.NUMBER_OUT_OF_RANGE.format(
                        LottoConfig.MIN_NUMBER.getValue(),
                        LottoConfig.MAX_NUMBER.getValue()
                ));
    }

    @Test
    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외가 발생한다. (0)")
    void createLottoWithNumberUnderRange() {
        // given
        List<Integer> numbers = List.of(0, 1, 2, 3, 4, 5);

        // when & then
        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.NUMBER_OUT_OF_RANGE.format(
                        LottoConfig.MIN_NUMBER.getValue(),
                        LottoConfig.MAX_NUMBER.getValue()
                ));
    }

    @Test
    @DisplayName("contains 메서드가 정확히 동작하는지 확인한다.")
    void containsNumber() {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThat(lotto.contains(3)).isTrue();
        assertThat(lotto.contains(7)).isFalse();
    }

    @Test
    @DisplayName("countMatchingNumbers 메서드가 정확히 동작하는지 확인한다.")
    void countMatchingNumbers() {
        // given
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(4, 5, 6, 7, 8, 9));

        // when
        int matchCount = lotto1.countMatchingNumbers(lotto2);

        // then
        assertThat(matchCount).isEqualTo(3);
    }
}
