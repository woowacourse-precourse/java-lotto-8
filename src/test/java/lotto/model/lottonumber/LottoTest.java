package lotto.model.lottonumber;

import lotto.model.LottoFeature;
import lotto.model.exception.ModelErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class LottoTest {

    @Test
    @DisplayName("로또 번호의 개수가 " + LottoFeature.NUMBER_COUNT + "개 넘어가면 예외가 발생한다")
    void fail_lottoNumbersMoreThanNumberCountTest() {
        // given
        List<Integer> numbers = IntStream.rangeClosed(1, LottoFeature.NUMBER_COUNT + 1).boxed().toList();
        // when
        // then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> Lotto.of(numbers))
                .withMessage(ModelErrorMessage.NUMBER_COUNT_EXCEEDED.getMessage());
    }

    @Test
    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다")
    void fail_lottoNumbersContainsDuplicateNumberTest() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 1);
        // when
        // then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> Lotto.of(numbers))
                .withMessage(ModelErrorMessage.NUMBER_DUPLICATED.getMessage());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    @DisplayName("로또 번호가 " + LottoFeature.MIN_NUMBER + "보다 크고" + LottoFeature.MAX_NUMBER + "작지 않으면 예외가 발생한다")
    void fail_lottoNumbersOutOfRangeTest(int number) {
        // given
        List<Integer> numbers = List.of(number, 1, 2, 3, 4, 5);
        // when
        // then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> Lotto.of(numbers))
                .withMessage(ModelErrorMessage.OUT_OF_LOTTO_NUMBER_RANGE.getMessage());
    }

    @ParameterizedTest
    @CsvSource({"1, true", "2, false"})
    @DisplayName("로또 번호에 어떤 번호가 포함되어있는지 boolean을 리턴한다")
    void success_lottoNumberContainsNumberTest(int number, boolean expected) {
        // given
        List<Integer> numbers = List.of(1, 3, 4, 5, 6, 7);
        Lotto lotto = Lotto.of(numbers);
        // when
        boolean contains = lotto.contains(number);
        // then
        assertThat(contains).isEqualTo(expected);
    }

    @Test
    @DisplayName("로또 번호와 다른 로또 번호와 일치하는 개수를 반환한다")
    void success_getMatchCountTest() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> matchNumbers = List.of(1, 2, 3, 4, 5, 7);
        Lotto lotto = Lotto.of(numbers);
        // when
        int matchedCount = lotto.getMatchedCount(matchNumbers);
        // then
        assertThat(matchedCount).isEqualTo(5);
    }
}
