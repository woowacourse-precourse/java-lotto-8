package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class LottoRankTest {
    static Stream<Arguments> arguments() {
        return Stream.of(
                Arguments.arguments(6,false, LottoRank.FIRST_PRIZE),
                Arguments.arguments(5,true, LottoRank.SECOND_PRIZE),
                Arguments.arguments(5,false, LottoRank.THIRD_PRIZE),
                Arguments.arguments(4,false, LottoRank.FOURTH_PRIZE),
                Arguments.arguments(3,false, LottoRank.FIFTH_PRIZE),
                Arguments.arguments(2,false, LottoRank.NO_PRIZE)
        );
    }

    @ParameterizedTest(name = "당첨 번호 개수 : {0}, 보너스 번호 당첨 : {1}, 순위 : {2}")
    @MethodSource("arguments")
    void 일치한_당첨_번호_개수와_보너스_번호_일치_여부에_따라_알맞게_순위를_매겨야_한다(int matchCount, boolean matchBonusNumber, LottoRank rank) {
        assertThat(LottoRank.matchRank(matchCount, matchBonusNumber)).isEqualTo(rank);
    }
}
