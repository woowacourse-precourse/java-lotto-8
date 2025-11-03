package lotto.domain;

import java.util.List;
import lotto.util.LottoUtil;

public class LottoDisplay {
    public static void displayLottosNumbers(List<Lotto> lottos) {
        StringBuilder sb = new StringBuilder();

        sb.append(lottos.size() + "개를 구매했습니다.\n");
        sb.append(formatLottos(lottos));

        System.out.println(sb);
    }

    private static String formatLottos(List<Lotto> lottos) {
        String result = "";

        for (Lotto lotto : lottos) {
            result += "[";
            for (int i = 0; i < lotto.getNumbers().size(); i++) {
                result += formatNumber(lotto.getNumbers(), i);
            }
            result += "]\n";
        }
        return result;
    }

    private static String formatNumber(List<Integer> numbers, int idx) {
        if (idx == numbers.size() - 1) {
            return String.valueOf(numbers.get(idx));
        }
        return numbers.get(idx) + ", ";
    }

    public static void displayLottoStatistics(List<Lotto> lottos, WinningLotto winningLotto) {
        StringBuilder sb = new StringBuilder();

        sb.append("당첨 통계\n---\n");
        sb.append(formatLottoInformation(lottos, winningLotto));
        sb.append("총 수익률은 " + LottoUtil.calculateRateOfReturn(lottos, winningLotto) + "%입니다.");

        System.out.println(sb);
    }

    private static String formatLottoInformation(List<Lotto> lottos, WinningLotto winningLotto) {
        String result = "";
        int[] rankCounts = calculateRankCounts(lottos, winningLotto);

        for (int rank = 5; rank >= 1; rank--) {
            LottoRank lottoRank = LottoRank.getLottoRankByRank(rank);
            result += lottoRank.getNormalWinningCount() + "개 일치";
            if (lottoRank.getBonusWinningCount() == 1) {
                result += ", 보너스 볼 일치";
            }
            result += " (" + formatWinningMoney(lottoRank.getWinningMoney()) + "원) - " + rankCounts[rank - 1] + "개\n";
        }
        return result;
    }

    private static int[] calculateRankCounts(List<Lotto> lottos, WinningLotto winningLotto) {
        int[] rankCounts = new int[6];

        for (Lotto lotto : lottos) {
            rankCounts[lotto.calculateRank(winningLotto) - 1] += 1;
        }
        return rankCounts;
    }

    private static String formatWinningMoney(int winningMoney) {
        return String.format("%,d", winningMoney);
    }
}
