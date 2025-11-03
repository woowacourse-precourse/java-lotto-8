package lotto;

import java.util.List;
import java.util.Map;

public class OutputFormatter {

    public static String formatLottoCount(int count) {
        return count + "개를 구매했습니다.";
    }

    public static String formatLottoNumbers(Lotto lotto) {
        List<Integer> numbers = lotto.getNumbers();
        return numbers.toString();
    }

    public static String formatWinningStatistics(Map<WinningRank, Integer> rankCount) {
        StringBuilder sb = new StringBuilder();
        sb.append("당첨 통계\n");
        sb.append("---\n");
        sb.append(formatRankCount(WinningRank.FIFTH, rankCount));
        sb.append(formatRankCount(WinningRank.FOURTH, rankCount));
        sb.append(formatRankCount(WinningRank.THIRD, rankCount));
        sb.append(formatRankCount(WinningRank.SECOND, rankCount));
        sb.append(formatRankCount(WinningRank.FIRST, rankCount));
        return sb.toString();
    }

    private static String formatRankCount(WinningRank rank, Map<WinningRank, Integer> rankCount) {
        if (rank == WinningRank.NONE) {
            return "";
        }
        int count = rankCount.getOrDefault(rank, 0);
        String description = getRankDescription(rank);
        return description + " - " + count + "개\n";
    }

    private static String getRankDescription(WinningRank rank) {
        if (rank == WinningRank.FIRST) {
            return "6개 일치 (2,000,000,000원)";
        }
        if (rank == WinningRank.SECOND) {
            return "5개 일치, 보너스 볼 일치 (30,000,000원)";
        }
        if (rank == WinningRank.THIRD) {
            return "5개 일치 (1,500,000원)";
        }
        if (rank == WinningRank.FOURTH) {
            return "4개 일치 (50,000원)";
        }
        if (rank == WinningRank.FIFTH) {
            return "3개 일치 (5,000원)";
        }
        return "";
    }

    public static String formatReturnRate(double returnRate) {
        String formattedRate = formatDecimal(returnRate);
        return "총 수익률은 " + formattedRate + "%입니다.";
    }

    private static String formatDecimal(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}

