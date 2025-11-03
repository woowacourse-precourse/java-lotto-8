package lotto;

import constants.LottoErrorMessage;
import data.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(LottoErrorMessage.NOT_LOTTO_NUMBER_COUNT);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(LottoErrorMessage.DUPLICATE_NUMBERS);
    }

    @DisplayName("로또 번호가 1보다 작거나 45 보다 크면 예외가 발생한다.")
    @Test
    void checkIfNumbersAreInRange() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 100)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(LottoErrorMessage.NUMBER_OUT_OF_RANGE);

        assertThatThrownBy(() -> new Lotto(List.of(-1, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(LottoErrorMessage.NUMBER_OUT_OF_RANGE);
    }

    @DisplayName("로또 번호가 중복 되면")
    void checkIfDuplicate() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("Lotto 클래스의 getNumbers 함수는 저장된 숫자를 오름차순으로 반환한다.")
    @Test
    void getNumbersTest() {
        Lotto testLotto = new Lotto(List.of(6, 5, 4, 3, 2, 1));

        assertThat(testLotto.getNumbers())
                .contains(1, 2, 3, 4, 5, 6)
                .isSorted();
    }
}
