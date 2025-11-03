package model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class MatchManagerTest {
    static Stream<Arguments> lottoNumbers() {
        return Stream.of(
                Arguments.of(
                        List.of(1, 3, 5, 7, 9, 11),
                        List.of(1, 5, 9, 13, 14, 15),
                        3
                ),
                Arguments.of(
                        List.of(1, 2, 3, 4, 5, 6),
                        List.of(7, 8, 9, 10, 11, 12),
                        0
                ),
                Arguments.of(
                        List.of(1, 2, 3, 4, 5, 6),
                        List.of(6, 5, 4, 3, 2, 1),
                        6
                )
        );
    }

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(List.of(1,2,3,4,5,6), 7,  false),
                Arguments.of(List.of(1,2,3,4,5,7), 1,  true),
                Arguments.of(List.of(1,2,3,4,5,7), 2,  true),
                Arguments.of(List.of(1,2,3,4,7,8), 8,  true),
                Arguments.of(List.of(1,2,3,7,8,9), 10, false),
                Arguments.of(List.of(1,2,7,8,9,10),11, false)
        );
    }

    @DisplayName("로또 번호 일치 개수 테스트")
    @ParameterizedTest(name = "[{index}] 당첨번호: {0}, 복권번호: {1}, 기대 일치 개수: {2}개")
    @MethodSource("lottoNumbers")
    void 로또_번호_일치_계산_테스트(List<Integer> winningNumbers, List<Integer> lottoNumbers, int expected){
        int matchNum = MatchManager.countMatches(winningNumbers, lottoNumbers);
        assertThat(matchNum).isEqualTo(expected);
    }

    @DisplayName("보너스 번호 일치 여부 테스트")
    @ParameterizedTest(name = "[{index}] 보너스 번호:{1}, 복권번호: {0} 일치여부: {2}")
    @MethodSource("cases")
    void 보너스_번호_일치_여부_테스트(List<Integer> lottoNumbers, int bonusNumber, boolean expected){
        boolean isMatched = MatchManager.bonusMatch(bonusNumber,lottoNumbers);
        assertThat(isMatched).isEqualTo(expected);
    }
}
