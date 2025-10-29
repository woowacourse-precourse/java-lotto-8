package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.IntStream;
import lotto.exception.ErrorCode;
import org.junit.jupiter.api.Test;

class LottoTest {

    @Test
    void 로또_번호의_개수가_일정_개수를_넘어가면_예외가_발생한다() {
        List<Integer> numbers = IntStream.rangeClosed(1, Lotto.LOTTO_NUMBER_COUNT + 1)
                .boxed()
                .toList();

        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_LOTTO_SIZE.getMessage());
    }

    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        int duplicateNumber = 5;
        List<Integer> numbers = List.of(1, 2, 3, 4, duplicateNumber, duplicateNumber);

        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.DUPLICATE_LOTTO_NUMBER.getMessage());
    }
}
