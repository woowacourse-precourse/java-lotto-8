package lotto.view;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.LottoRank;
import lotto.util.NumberUtil;

public class OutputView {
    private final String purchasedLottoMessage = "개를 구매했습니다.";
    private final String winningResultMessage = "당첨 통계\n---";
    private final String rateOfReturnMessage = "총 수익률은 %s%%입니다.";

    public void purchasedLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + purchasedLottoMessage);

        lottos.forEach((lotto -> System.out.println(lotto.getNumbers())));
    }

    public void showWinningResult(Map<LottoRank, Integer> lottoResult) {
        System.out.println(winningResultMessage);

        LottoRank[] ranks = LottoRank.values();
        List<LottoRank> lottoRankList = Arrays.stream(ranks).toList();

        for (LottoRank rank : lottoRankList) {
            int count = lottoResult.getOrDefault(rank, 0);
            getWinningMessage(count, rank);
        }
    }

    public void showReturnOfRate(BigDecimal rate) {
        BigDecimal roundedRate = NumberUtil.roundToOneDecimal(rate);
        System.out.printf(rateOfReturnMessage, roundedRate.toPlainString());
    }

    private void getWinningMessage(int count, LottoRank rank) {
        if (rank == LottoRank.NO_PRIZE) {
            return;
        }
        System.out.printf("%d개 일치%s (%s원) - %d개%n",
                rank.getMatchingCount(), getBonusMessage(rank), rank.getPrizeToString(), count);
    }

    private String getBonusMessage(LottoRank rank) {
        if (rank.getHasBonus()) {
            return ", 보너스 볼 일치";
        }
        return "";
    }
}
