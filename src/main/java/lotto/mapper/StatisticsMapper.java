package lotto.mapper;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.domain.LottoResult;
import lotto.domain.Rank;
import lotto.dto.RankResultDTO;
import lotto.dto.StatisticsDTO;

public class StatisticsMapper {
    private static final String BASE_DESCRIPTION_FORMAT = "%d개 일치 (%s원)";
    private static final String BONUS_DESCRIPTION_FORMAT = "%d개 일치, 보너스 볼 일치 (%s원)";
    private static final String PRIZE_NUMBER_FORMAT = "%,d";

    public StatisticsDTO toStatisticsDTO(LottoResult result) {
        Map<Rank, Long> rankCounts = new EnumMap<>(result.getRankCounts());

        List<RankResultDTO> rankResults = Arrays.stream(Rank.values())
                .filter(rank -> rank != Rank.NONE)
                .map(rank -> {
                    String description = createRankDescription(rank);
                    long count = rankCounts.getOrDefault(rank, 0L);

                    return new RankResultDTO(description, count);
                })
                .toList();

        return new StatisticsDTO(rankResults, result.getRateOfReturn());
    }

    private String createRankDescription(Rank rank) {
        String prize = String.format(PRIZE_NUMBER_FORMAT, rank.getPrize());
        if (rank.hasBonusNumber()) {
            return String.format(BONUS_DESCRIPTION_FORMAT, rank.getMatchedNumberCount(), prize);
        }
        return String.format(BASE_DESCRIPTION_FORMAT, rank.getMatchedNumberCount(), prize);
    }
}
