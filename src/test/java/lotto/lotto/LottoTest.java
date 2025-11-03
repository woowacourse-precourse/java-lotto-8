package lotto.lotto;

import static org.assertj.core.api.Assertions.assertThat;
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

class LottoTest {

    @Nested
    @DisplayName("생성자 테스트")
    class ConstructorTest {
        @Test
        @DisplayName("로또 번호의 개수가 6개를 초과하면 예외가 발생한다")
        void shouldThrowExceptionWhenNumberCountExceedsSix() {
            assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                    .isInstanceOf(LottoException.class)
                    .hasMessage("[ERROR] 로또 개수가 맞지 않습니다.");
        }

        @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다")
        @Test
        void shouldThrowExceptionWhenDuplicateNumbersExist() {
            assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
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
        @DisplayName("로또 번호가 1부터 45 범위를 벗어나면 예외가 발생한다")
        void shouldThrowExceptionWhenNumbersIsRangeOutOfBounds(List<Integer> numbers) {
            // given
            // when
            // then
            assertThatThrownBy(() -> new Lotto(numbers))
                    .isInstanceOf(LottoException.class)
                    .hasMessage("[ERROR] 로또 범위에 맞지 않는 숫자 입니다.");
        }
    }

    @Nested
    @DisplayName("getRank() 테스트")
    class GetRankTest {
        static Stream<Arguments> lottoRankTestCases() {
            return Stream.of(
                    Arguments.of(Arrays.asList(1, 2, 3, 4, 5, 6), 10, "FIRST"),
                    Arguments.of(Arrays.asList(1, 2, 3, 4, 5, 16), 6, "SECOND"),
                    Arguments.of(Arrays.asList(1, 2, 3, 4, 5, 16), 10, "THIRD"),
                    Arguments.of(Arrays.asList(1, 2, 3, 4, 15, 16), 10, "FOURTH"),
                    Arguments.of(Arrays.asList(1, 2, 3, 4, 15, 16), 6, "FOURTH"),
                    Arguments.of(Arrays.asList(1, 2, 3, 14, 15, 16), 6, "FIFTH"),
                    Arguments.of(Arrays.asList(1, 2, 3, 14, 15, 16), 10, "FIFTH"),
                    Arguments.of(Arrays.asList(1, 2, 13, 14, 15, 16), 10, "MISS"),
                    Arguments.of(Arrays.asList(1, 2, 13, 14, 15, 16), 6, "MISS"),
                    Arguments.of(Arrays.asList(1, 12, 13, 14, 15, 16), 10, "MISS"),
                    Arguments.of(Arrays.asList(1, 12, 13, 14, 15, 16), 6, "MISS"),
                    Arguments.of(Arrays.asList(11, 12, 13, 14, 15, 16), 10, "MISS"),
                    Arguments.of(Arrays.asList(11, 12, 13, 14, 15, 16), 6, "MISS")
            );
        }

        @ParameterizedTest
        @MethodSource("lottoRankTestCases")
        @DisplayName("당첨 숫자와 보너스 숫자가 제공될때 올바른 로또 당첨 순위를 반환한다")
        void shouldReturnLottoRankWhenWinningNumbersAndBonusNumberProvided(
                List<Integer> winningNumbers, int bonusNumber, LottoRank expectedRank) {
            // given
            Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
            WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

            // when
            LottoRank actualRank = lotto.getRank(winningLotto);

            // then
            assertThat(actualRank).isNotNull();
            assertThat(actualRank).isEqualTo(expectedRank);
        }
    }

    @Nested
    @DisplayName("toString() 테스트")
    class ToStringTest {
        static Stream<Arguments> formattedNumberStrings() {
            return Stream.of(
                    Arguments.of(Arrays.asList(43, 1, 15, 34, 4, 6), "[1, 4, 6, 15, 34, 43]"),
                    Arguments.of(Arrays.asList(42, 3, 1, 34, 4, 20), "[1, 3, 4, 20, 34, 42]"),
                    Arguments.of(Arrays.asList(41, 4, 15, 34, 2, 10), "[2, 4, 10, 15, 34, 41]")
            );
        }

        @ParameterizedTest
        @MethodSource("formattedNumberStrings")
        @DisplayName("숫자가 오름차순으로 정렬되어 '[숫자, ...]' 형식의 문자열을 반환한다")
        void shouldReturnCorrectStringWhenNumbersValid(List<Integer> numbers, String expectedString) {
            // given
            Lotto lotto = new Lotto(numbers);

            // when
            String actualString = lotto.toString();

            // then
            assertThat(actualString).isNotNull();
            assertThat(actualString).isEqualTo(expectedString);
        }
    }

}
