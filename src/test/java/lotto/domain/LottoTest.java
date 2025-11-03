package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LottoTest {

    static Stream<Arguments> invalidLottoNumbers() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5, 6, 7)),  // 7개
                Arguments.of(List.of(1, 2, 3, 4, 5)),        // 5개
                Arguments.of(List.of(1, 2, 3, 4, 5, 5)),     // 중복
                Arguments.of(List.of(0, 1, 2, 3, 4, 5)),     // 1 미만
                Arguments.of(List.of(1, 2, 3, 4, 5, 46))     // 45 초과
        );
    }

    static Stream<Arguments> validLottoNumbers() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5, 6)),      // 최소값 1 포함
                Arguments.of(List.of(40, 41, 42, 43, 44, 45)) // 최대값 45 포함
        );
    }

    static Stream<Arguments> lottoMatchCases() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), 6),    // 6개 일치
                Arguments.of(List.of(1, 2, 3, 4, 5, 7), 5),    // 5개 일치
                Arguments.of(List.of(1, 2, 3, 4, 7, 8), 4),    // 4개 일치
                Arguments.of(List.of(1, 2, 3, 7, 8, 9), 3),    // 3개 일치
                Arguments.of(List.of(1, 2, 7, 8, 9, 10), 2),   // 2개 일치
                Arguments.of(List.of(1, 7, 8, 9, 10, 11), 1),  // 1개 일치
                Arguments.of(List.of(7, 8, 9, 10, 11, 12), 0)  // 0개 일치
        );
    }

    @ParameterizedTest
    @MethodSource("invalidLottoNumbers")
    @DisplayName("잘못된 로또 번호로 생성하면 예외가 발생한다")
    void 잘못된_로또_번호로_생성하면_예외가_발생한다(List<Integer> numbers) {
        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @MethodSource("validLottoNumbers")
    @DisplayName("경계값을 테스트한다")
    void 경계값을_테스트한다(List<Integer> numbers) {
        Lotto lotto = new Lotto(numbers);

        assertThat(lotto).isNotNull();
    }

    @ParameterizedTest
    @MethodSource("lottoMatchCases")
    @DisplayName("일치하는 번호 개수를 계산한다")
    void 일치하는_번호_개수를_계산한다(List<Integer> candidateNumbers, int expected) {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        int count = lotto.countSameNumber(candidateNumbers);

        assertThat(count).isEqualTo(expected);
    }
}
