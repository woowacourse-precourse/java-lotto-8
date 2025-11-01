package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumbersTest {

    @DisplayName("WinningNumbers를 생성할 때 번호 개수가 6개가 아니면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {5, 7, 10})
    void WinningNumbers를_생성할_때_번호_개수가_6개가_아니면_예외가_발생한다(int size) {
        List<Integer> numbers = IntStream.rangeClosed(1, size).boxed().toList();

        assertThatThrownBy(() -> WinningNumbers.of(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("WinningNumbers를 생성할 때 번호가 중복되면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,5", "10,20,30,40,40,45"})
    void WinningNumbers를_생성할_때_번호가_중복되면_예외가_발생한다(String numbersStr) {
        List<Integer> numbers = Stream.of(numbersStr.split(","))
                .map(Integer::parseInt)
                .toList();

        assertThatThrownBy(() -> WinningNumbers.of(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("WinningNumbers를 생성할 때 번호가 범위를 벗어나면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {0, -1, 46})
    void WinningNumbers를_생성할_때_번호가_범위를_벗어나면_예외가_발생한다(int invalidNumber) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, invalidNumber);

        assertThatThrownBy(() -> WinningNumbers.of(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @DisplayName("WinningNumbers를 정상적인 번호로 생성할 수 있다")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,6", "10,15,20,25,30,35"})
    void WinningNumbers를_정상적인_번호로_생성할_수_있다(String numbersStr) {
        List<Integer> numbers = Stream.of(numbersStr.split(","))
                .map(Integer::parseInt)
                .toList();

        WinningNumbers winningNumbers = WinningNumbers.of(numbers);
        for (int number : numbers) {
            assertThat(winningNumbers.contains(number)).isTrue();
        }
    }

    @DisplayName("countMatch 메서드는 Lotto와 일치하는 번호의 개수를 정확히 반환한다")
    @ParameterizedTest
    @CsvSource(value = {
            "1,2,3,4,5,6:1,2,3,4,5,6:6",
            "1,2,3,4,5,6:4,5,6,7,8,9:3",
            "1,2,3,4,5,6:7,8,9,10,11,12:0"
    }, delimiter = ':')
    void countMatch_메서드는_Lotto와_일치하는_번호의_개수를_정확히_반환한다(String winningStr, String lottoStr, int expectedCount) {
        List<Integer> winningNumbersList = Stream.of(winningStr.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
        List<Integer> lottoNumbersList = Stream.of(lottoStr.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();

        WinningNumbers winningNumbers = WinningNumbers.of(winningNumbersList);
        Lotto lotto = Lotto.of(lottoNumbersList);

        assertThat(winningNumbers.countMatch(lotto)).isEqualTo(expectedCount);
    }

}
