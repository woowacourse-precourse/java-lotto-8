package lotto.lotto;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.game.Money;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoRankTest {

    @ParameterizedTest
    @CsvSource(
            value = {
                    "6, false, 2_000_000_000, FIRST",
                    "5, true, 30_000_000, SECOND",
                    "5, false, 1_500_000, THIRD",
                    "4, false, 50_000, FOURTH",
                    "4, true, 50_000, FOURTH",
                    "3, false, 5_000, FIFTH",
                    "3, true, 5_000, FIFTH",
                    "2, false, 0, MISS",
                    "2, true, 0, MISS",
                    "1, false, 0, MISS",
                    "1, true, 0, MISS",
                    "0, false, 0, MISS",
                    "0, true, 0, MISS",
            }
    )
    @DisplayName("matchCount와 isBonus가 제공 되었을때 올바른 rank가 반환된다")
    void shouldReturnCorrectRankWhenMatchCountAndIsBonusProvided(
            int matchCount, boolean isBonus, int expectedPrize, LottoRank expectedRank) {
        // given
        // when
        LottoRank actualRank = LottoRank.of(matchCount, isBonus);

        // then
        Money expectedMoney = new Money(expectedPrize);

        assertThat(actualRank).isEqualTo(expectedRank);
        assertThat(actualRank.getPrize())
                .isEqualTo(expectedMoney);
    }

}
