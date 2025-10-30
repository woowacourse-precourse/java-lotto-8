package model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.stream.Stream;
import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class CountMatchNumTest {
    static Stream<Arguments> lottoNumbers() {
        return Stream.of(
                Arguments.of(
                        new Lotto(List.of(1, 3, 5, 7, 9, 11)),
                        new Lotto(List.of(1, 5, 9, 13, 14, 15)),
                        3
                ),
                Arguments.of(
                        new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                        new Lotto(List.of(7, 8, 9, 10, 11, 12)),
                        0
                ),
                Arguments.of(
                        new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                        new Lotto(List.of(6, 5, 4, 3, 2, 1)),
                        6
                )
        );
    }

    @DisplayName("로또 번호 일치 계산 테스트")
    @ParameterizedTest(name = "[{index}] 당첨번호: {0}, 복권번호: {1}, 기대 일치 개수: {2}개")
    @MethodSource("lottoNumbers")
    void 로또_번호_일치_계산_테스트(Lotto winning, Lotto lotto, int expected){
        //given
        LottoMatcher matcher = new LottoMatcher(winning,lotto);

        //when
        int matchNum = matcher.countMatchedNumbers();

        //then
        assertThat(matchNum).isEqualTo(expected);
    }
}
