package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class LottoRankTest {

    @DisplayName("일치하는 숫자의 개수와 보너스 점수 일치 여부에 따라 올바른 로또 당첨 등수를 반환한다")
    @ParameterizedTest
    @CsvSource({
            "6, false, FIRST",
            "5, true, SECOND",
            "5, false, THIRD",
            "4, false, FOURTH",
            "3, false, FIFTH",
            "2, false, MISS",
            "1, true, MISS",
            "0, true, MISS"
    })
    void checkRank(int matchCount, boolean hasBonus, LottoRank expected) {
        LottoRank lottoRank = LottoRank.checkRank(matchCount, hasBonus);
        assertThat(lottoRank).isEqualTo(expected);
    }

    @DisplayName("당첨 정보를 통해 총 상금을 계산한다")
    @Test
    void calculateTotalPrize() {
        Map<LottoRank, Integer> results = new EnumMap<>(LottoRank.class);
        results.put(LottoRank.FIRST, 1);
        results.put(LottoRank.SECOND, 0);
        results.put(LottoRank.THIRD, 3);
        results.put(LottoRank.FOURTH, 0);
        results.put(LottoRank.FIFTH, 0);
        results.put(LottoRank.MISS, 2);

        long expected = 2000000000L + 1500000L * 3;
        long totalPrize = LottoRank.calculateTotalPrize(results);

        assertThat(totalPrize).isEqualTo(expected);

    }
}
