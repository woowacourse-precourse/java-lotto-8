package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.domain.LottoNumbers;
import lotto.error.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoNumbersTest {

    @Test
    @DisplayName("유효한 로또 번호로 객체를 생성한다.")
    void createValidLottoNumbers() {
        LottoNumbers numbers = new LottoNumbers(List.of(1, 2, 3, 4, 5, 6));

        assertThat(numbers.getNumbers()).hasSize(6);
        assertThat(numbers.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }



    @Test
    @DisplayName("번호가 6개가 아니면 예외가 발생한다.")
    void createLottoNumbersWithInvalidSize() {
        assertThatThrownBy(() -> new LottoNumbers(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_LOTTO_SIZE.message());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 46, 100, -1})
    @DisplayName("1~45 범위를 벗어나면 예외가 발생한다.")
    void createLottoNumbersWithOutOfRange(int number) {
        assertThatThrownBy(() -> new LottoNumbers(List.of(1, 2, 3, 4, 5, number)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_LOTTO_RANGE.message());
    }

    @Test
    @DisplayName("중복된 번호가 있으면 예외가 발생한다.")
    void createLottoNumbersWithDuplication() {
        assertThatThrownBy(() -> new LottoNumbers(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_LOTTO_DUPLICATE.message());
    }

    @Test
    @DisplayName("특정 번호의 포함 여부를 확인한다.")
    void contains() {
        LottoNumbers numbers = new LottoNumbers(List.of(1, 2, 3, 4, 5, 6));

        assertThat(numbers.hasNumber(1)).isTrue();
        assertThat(numbers.hasNumber(7)).isFalse();
    }
}
