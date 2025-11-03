package lotto;

import lotto.constants.ErrorMessages;
import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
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

    @DisplayName("null이면 예외")
    @Test
    void create_whenNull_thenThrowsIllegalArgumentException() {
        // given
        List<Integer> input = null;

        // when & then
        assertThatThrownBy(() -> new Lotto(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.NULL_NUMBERS);
    }

    @DisplayName("범위(1~45)를 넘어갈시 예외")
    @Test
    void create_whenContainsOutOfRangeNumbers_theThrowsIllegalArgumentException() {
        // given
        List<Integer> outOfRangeNumbers = List.of(0, 2, 3, 4, 5, 6);

        // when & then
        assertThatThrownBy(() -> new Lotto(outOfRangeNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.RANGE_INVALID);
    }

    @DisplayName("로또 정상 생성 확인 -> 번호를 오름차순으로 정렬")
    @Test
    void create_whenCreateLotto_thenAlwaysReturnAscendingOrder() {
        // given
        List<Integer> input = List.of(4, 2, 3, 1, 5, 6);

        // when
        Lotto lotto = new Lotto(input);

        //then
        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("로또 정상 생성 확인 -> 방어적 복사된 변경 불가 리스트 반환")
    @Test
    void create_whenValidNumbers_thenReturnUnmodifiableList() {
        // given
        List<Integer> input = List.of(4, 2, 3, 1, 5, 6);
        Lotto lotto = new Lotto(input);

        // then
        assertThatThrownBy(() -> lotto.getNumbers().add(9))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @DisplayName("로또 정상 생성 확인 -> 입력 변경의 영향을 받지 않음(방어적 복사)")
    @Test
    void create_whenInputCleared_thenNumbersRemainUnchanged() {
        // given: 가변 리스트로 준비
        List<Integer> input = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto = new Lotto(input);

        // when
        input.clear();

        // then
        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }
}


