package lotto.lotto;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import lotto.error.LottoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class WinningLottoTest {

    @Nested
    @DisplayName("생성자 테스트")
    class ConstructorTest {
        @Test
        @DisplayName("Lotto Count와 숫자가 다를때 예외를 발생한다")
        void shouldThrowExceptionWhenWinningNumberCountIsNotSameAsLottoCount() {
            // given
            List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5);
            int bonusNumber = 6;

            // when
            // then
            assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                    .isInstanceOf(LottoException.class)
                    .hasMessage("[ERROR] 로또 개수가 맞지 않습니다.");
        }

        @Test
        @DisplayName("우승 번호에 중복된 숫자가 있으면 예외가 발생한다")
        void shouldThrowExceptionWhenDuplicateNumbersExist() {
            // given
            List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 5);
            int bonusNumber = 6;

            // when
            // then
            assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                    .isInstanceOf(LottoException.class)
                    .hasMessage("[ERROR] 중복된 숫자가 있습니다.");
        }

        static Stream<Arguments> outOfRangeNumbers() {
            return Stream.of(
                    Arguments.of(Arrays.asList(46, 1, 15, 34, 4, 6)),
                    Arguments.of(Arrays.asList(45, 1, 15, 34, 4, 0)),
                    Arguments.of(Arrays.asList(45, 1, 15, 34, -4, 0))
            );
        }

        @ParameterizedTest
        @MethodSource("outOfRangeNumbers")
        @DisplayName("우승 번호가 1부터 45 범위를 벗어나면 예외가 발생한다")
        void shouldThrowExceptionWhenNumbersIsRangeOutOfBounds(List<Integer> numbers) {
            // given
            int bonusNumber = 7;
            // when
            // then
            assertThatThrownBy(() -> new WinningLotto(numbers, bonusNumber))
                    .isInstanceOf(LottoException.class)
                    .hasMessage("[ERROR] 로또 범위에 맞지 않는 숫자 입니다.");
        }

        @Test
        @DisplayName("보너스 번호가 1부터 45 범위를 벗어나면 예외가 발생한다")
        void shouldThrowExceptionWhenBonusNumberIsRangeOutOfBounds() {
            // given
            List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
            int bonusNumber = 46;

            // when
            // then
            assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                    .isInstanceOf(LottoException.class)
                    .hasMessage("[ERROR] 로또 범위에 맞지 않는 숫자 입니다.");
        }
    }

}
