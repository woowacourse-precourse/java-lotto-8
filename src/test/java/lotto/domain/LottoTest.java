package lotto.domain;

import static lotto.constant.ErrorMessage.DUPLICATE_NUMBER;
import static lotto.constant.ErrorMessage.INVALID_LOTTO_COUNT;
import static lotto.constant.ErrorMessage.OUT_OF_RANGE_NUMBER;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.List;
import java.util.stream.Stream;
import lotto.constant.LottoPolicy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("로또 관련 테스트")
class LottoTest {

    @Nested
    @DisplayName("생성자 유효성 검증")
    class ConstructorValidation {

        @DisplayName("[예외] 로또 번호의 개수가 6개를 넘어가면 예외가 발생한다.")
        @Test
        void 로또_번호의_개수가_6개를_넘어가면_예외가_발생한다() {
            // act & assert
            assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(INVALID_LOTTO_COUNT.getMessage(LottoPolicy.LOTTO_COUNT));
        }

        @DisplayName("[예외] 로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
        @Test
        void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
            // act & assert
            assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(DUPLICATE_NUMBER.getMessage());
        }

        @DisplayName("[예외] 각 숫자가 1 ~ 45 범위를 벗어나면 예외가 발생한다.")
        @ParameterizedTest
        @ValueSource(ints = {0, 46})
        void 로또_번호가_1부터_45_범위를_벗어나면_예외가_발생한다(int invalidNumber) {
            // act & assert
            assertThatThrownBy(() -> new Lotto(List.of(invalidNumber, 2, 3, 4, 5, 6)))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(OUT_OF_RANGE_NUMBER.getMessage(LottoPolicy.MIN_NUMBER, LottoPolicy.MAX_NUMBER));
        }


        @DisplayName("[예외] 모든 조건을 만족하면 예외가 발생하지 않는다")
        @Test
        void 모든_조건을_만족하면_예외가_발생하지_않는다() {
            // act & assert
            assertDoesNotThrow(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6)));
        }
    }

    @Nested
    @DisplayName("동작 검증")
    class BehaviorValidation {

        @DisplayName("[성공] 두 로또 간 일치하는 숫자 개수를 반환한다")
        @ParameterizedTest(name = "{0} vs {1} -> {2}개 일치")
        @MethodSource("로또_번호_쌍")
        void 일치하는_숫자_개수를_반환한다(List<Integer> lotto1Nums, List<Integer> lotto2Nums, int expectedMatchCount) {
            // arrange
            Lotto lotto1 = new Lotto(lotto1Nums);
            Lotto lotto2 = new Lotto(lotto2Nums);

            // act
            int matchCount = lotto1.countMatchingNumbers(lotto2);

            // assert
            assertThat(matchCount).isEqualTo(expectedMatchCount);
        }

        static Stream<Arguments> 로또_번호_쌍() {
            return Stream.of(
                    Arguments.of(List.of(1, 2, 3, 4, 5, 6),
                            List.of(1, 2, 3, 4, 5, 6),
                            6),

                    Arguments.of(List.of(1, 2, 3, 4, 5, 6),
                            List.of(4, 5, 6, 7, 8, 9),
                            3),

                    Arguments.of(List.of(1, 2, 3, 4, 5, 6),
                            List.of(10, 11, 12, 13, 14, 15),
                            0),

                    Arguments.of(List.of(1, 2, 3, 4, 5, 6),
                            List.of(6, 5, 4, 3, 2, 1),
                            6),

                    Arguments.of(List.of(10, 11, 12, 13, 14, 15),
                            List.of(14, 15, 20, 21, 22, 23),
                            2)
            );
        }
    }
}
