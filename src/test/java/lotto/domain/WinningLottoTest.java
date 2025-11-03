package lotto.domain;

import static lotto.constant.ErrorMessage.DUPLICATE_BONUS_NUMBER;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@DisplayName("당첨 번호 테스트")
public class WinningLottoTest {

    @Nested
    @DisplayName("생성자 유효성 검증")
    class ConstructorValidation {

        @DisplayName("[예외] 보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
        @Test
        void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
            // arrange
            Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
            BonusNumber bonusNumber = BonusNumber.of("6");

            // act & assert
            assertThatThrownBy(() -> WinningLotto.of(lotto, bonusNumber))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(DUPLICATE_BONUS_NUMBER.getMessage());
        }


        @DisplayName("[성공] 보너스 번호가 당첨 번호와 중복되지 않으면 예외가 발생하지 않는다")
        @Test
        void 보너스_번호가_당첨_번호와_중복되지_않으면_예외가_발생하지_않는다() {
            // arrange
            Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
            BonusNumber bonusNumber = BonusNumber.of("7");

            // act & assert
            assertDoesNotThrow(() -> WinningLotto.of(lotto, bonusNumber));
        }
    }

    @Nested
    @DisplayName("등수 반환")
    class RankReturn {

        WinningLotto winningLotto;

        @BeforeEach
        void setUp() {
            winningLotto = WinningLotto.of(new Lotto(List.of(1, 2, 3, 4, 5, 6)), BonusNumber.of("7"));
        }


        @DisplayName("[성공] 일치 개수와 보너스 여부에 따라 올바른 등수를 반환한다")
        @ParameterizedTest(name = "{0} -> {1}")
        @MethodSource("당첨_케이스")
        void 일치_개수와_보너스_여부에_따라_올바른_등수를_반환한다(List<Integer> targetNumbers, LottoRank expected) {
            // arrange
            Lotto target = new Lotto(targetNumbers);

            // act
            Optional<LottoRank> actual = winningLotto.calculateRank(target);

            // assert
            assertThat(actual).contains(expected);
        }


        static Stream<Arguments> 당첨_케이스() {
            return Stream.of(
                    Arguments.of(List.of(1, 2, 3, 4, 5, 6), LottoRank.FIRST),
                    Arguments.of(List.of(1, 2, 3, 4, 5, 7), LottoRank.SECOND),
                    Arguments.of(List.of(1, 2, 3, 4, 5, 12), LottoRank.THIRD),
                    Arguments.of(List.of(1, 2, 3, 4, 40, 43), LottoRank.FOURTH),
                    Arguments.of(List.of(1, 2, 3, 7, 8, 9), LottoRank.FIFTH)
            );
        }

        @DisplayName("[성공] 일치 개수가 3 미만이면 Optional.empty()를 반환한다")
        @ParameterizedTest(name = "{0} -> empty")
        @MethodSource("미당첨_케이스")
        void 일치_개수가_3_미만이면_빈_값을_반환한다(List<Integer> targetNumbers) {
            // arrange
            Lotto target = new Lotto(targetNumbers);

            // act
            Optional<LottoRank> actual = winningLotto.calculateRank(target);

            // assert
            assertThat(actual).isEmpty();
        }

        static Stream<Arguments> 미당첨_케이스() {
            return Stream.of(
                    Arguments.of(List.of(7, 8, 9, 10, 11, 12)),
                    Arguments.of(List.of(6, 7, 8, 9, 10, 11)),
                    Arguments.of(List.of(5, 6, 7, 8, 9, 10))
            );
        }
    }
}
