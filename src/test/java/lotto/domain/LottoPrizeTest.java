package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LottoPrizeTest {

    static Stream<Arguments> matchCountAndMatchBonusAndExpectedPrize() {
        return Stream.of(
                Arguments.arguments(6, false, LottoPrize.FIRST_PRIZE),      // 1순위
                Arguments.arguments(5, true, LottoPrize.SECOND_PRIZE),      // 2순위
                Arguments.arguments(5, false, LottoPrize.THIRD_PRIZE),      // 3순위
                Arguments.arguments(4, true, LottoPrize.FOURTH_PRIZE),      // 4순위
                Arguments.arguments(4, false, LottoPrize.FOURTH_PRIZE),     // 4순위
                Arguments.arguments(3, true, LottoPrize.FIFTH_PRIZE),       // 5순위
                Arguments.arguments(3, false, LottoPrize.FIFTH_PRIZE),      // 5순위
                Arguments.arguments(2, true, LottoPrize.NONE),              // 당첨 X
                Arguments.arguments(2, false, LottoPrize.NONE),             // 당첨 X
                Arguments.arguments(1, true, LottoPrize.NONE),              // 당첨 X
                Arguments.arguments(1, false, LottoPrize.NONE)              // 당첨 X
        );
    }

    @DisplayName("맞춘 개수랑 보너스 여부에 따른 당첨 순위 반환 테스트")
    @ParameterizedTest
    @MethodSource("matchCountAndMatchBonusAndExpectedPrize")
    void getPrizeTest(int matchCount, boolean matchBonus, LottoPrize expected) {
        // when
        LottoPrize prize = LottoPrize.getPrize(matchCount, matchBonus);

        // then
        assertThat(prize).isEqualTo(expected);
    }
}
