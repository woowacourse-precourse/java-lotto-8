package lotto.dto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.domain.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoRankCountTest {

    @DisplayName("Rank Map을 LottoRankCount 리스트로 변환한다")
    @Test
    void from_메서드로_변환() {
        Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);
        rankCounts.put(Rank.FIFTH, 1);
        rankCounts.put(Rank.NONE, 7);

        List<LottoRankCount> lottoRankCounts = LottoRankCount.from(rankCounts);

        assertThat(lottoRankCounts).hasSize(5);
        assertThat(lottoRankCounts.get(0).getCount()).isEqualTo(1);
    }

    @DisplayName("등수별 정보가 올바르게 매핑된다")
    @ParameterizedTest
    @CsvSource({"0, 3, false, 5000",
            "1, 4, false, 50000",
            "2, 5, false, 1500000",
            "3, 5, true, 30000000",
            "4, 6, false, 2000000000"
    })
    void 등수별_정보_매핑(int index, int matchCount, boolean hasBonus, int prize) {
        Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);

        List<LottoRankCount> lottoRankCounts = LottoRankCount.from(rankCounts);

        LottoRankCount rankCount = lottoRankCounts.get(index);
        assertThat(rankCount.getMatchCount()).isEqualTo(matchCount);
        assertThat(rankCount.hasBonus()).isEqualTo(hasBonus);
        assertThat(rankCount.getPrize()).isEqualTo(prize);
    }
}