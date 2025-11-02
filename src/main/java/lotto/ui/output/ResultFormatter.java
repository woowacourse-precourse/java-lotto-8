package lotto.ui.output;

import java.text.NumberFormat;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import lotto.dto.LottoResult;
import lotto.service.resultcalculator.LottoRank;

public class ResultFormatter {

    private static final String DESCRIPTION_FORMAT = """
            당첨 통계
            ---
            %s
            총 수익률은 %s%%입니다.""";
    private static final NumberFormat PRIZE_FORMATTER = NumberFormat.getNumberInstance(Locale.US);

    public String toResultOutputFormat(LottoResult lottoResult) {

        Map<LottoRank, Integer> rankingCounts = lottoResult.rankingCounts();

        String rankingDetails = formatRanking(rankingCounts);

        double roundedRate = roundRateOfReturn(lottoResult.rateOfReturn());
        String finalRateOutput = String.format("%.1f", roundedRate);

        return formatToFinalForm(rankingDetails, finalRateOutput);
    }

    private double roundRateOfReturn(double rate) {
        long roundedValue = Math.round(rate * 10);
        return roundedValue / 10.0;
    }

    private static String formatToFinalForm(String rankingDetails, String finalRateOutput) {
        return String.format(
                DESCRIPTION_FORMAT,
                rankingDetails,
                finalRateOutput
        );
    }

    private String formatRanking(Map<LottoRank, Integer> rankingCounts) {

        List<LottoRank> winningRanks = findAllRanks(rankingCounts);
        List<LottoRank> sortedRanks = reversedSortOfRanks(winningRanks);

        return sortedRanks.stream()
                .map(rank -> {
                            int count = rankingCounts.getOrDefault(rank, 0);
                            return formatRankDetail(rank, count);
                        }
                )
                .collect(Collectors.joining("\n"));
    }

    private static List<LottoRank> reversedSortOfRanks(List<LottoRank> winningRanks) {
        return winningRanks.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
    }

    private static List<LottoRank> findAllRanks(Map<LottoRank, Integer> rankingCounts) {
        return rankingCounts.keySet().stream()
                .filter(rank -> rank != LottoRank.MISS)
                .toList();
    }

    private String formatRankDetail(LottoRank rank, int count) {
        long prize = rank.getPrize();
        int matchCount = rank.getMatchCount();
        boolean matchBonus = rank.isMatchBonus();

        String formattedPrize = PRIZE_FORMATTER.format(prize);

        String matchInfo = formatMatchInfo(matchBonus, formattedPrize, matchCount);

        return String.format("%s - %d개", matchInfo, count);
    }

    private static String formatMatchInfo(boolean matchBonus, String formattedPrize, int matchCount) {
        if (matchBonus) {
            return String.format("5개 일치, 보너스 볼 일치 (%s원)", formattedPrize);
        }

        return String.format("%d개 일치 (%s원)", matchCount, formattedPrize);
    }
}