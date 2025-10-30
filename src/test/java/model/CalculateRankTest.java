package model;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CalculateRankTest {
    @DisplayName("등수 계산 테스트")
    @ParameterizedTest(name = "[{index}] 매칭 개수:{0}, 보너스 매칭:{1} , 등수={2}")
    @CsvSource(textBlock = """
                6, true, 1
                6, false, 1
                5, true, 2
                5, false, 3
                4, true, 4
                4, false, 4
                3, true, 5
                3, false, 5
                2, true, 6
                2, false, 6
                1, true, 6
                1, false, 6
                0, true, 6
                0, false, 6
            """)
    void 등수_계산_테스트(int matchNum, boolean isBonusMatched, int expectedRank) {
        //given
        Lotto lotto = new Lotto();

        //when
        int rank = lotto.calculateRank(matchNum, isBonusMatched);

        //then
        assertThat(rank).isEqualTo(expectedRank);
    }
}
