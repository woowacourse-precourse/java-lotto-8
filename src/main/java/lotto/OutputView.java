package lotto;

import java.util.List;
import java.util.Map;

public class OutputView {

    public void printQuantity(int quantity) {
        System.out.println(quantity + "개를 구매했습니다.");
    }

    public void printLottos(Lottos lottos) {
        System.out.println(lottos);
    }

    public void printResult(Map<LottoRank, Integer> winningResults) {
        List<LottoRank> orderedRanks = LottoRank.orderedByLowest();
        orderedRanks.forEach(orderedRank ->
                printRank(orderedRank, winningResults.getOrDefault(orderedRank, 0)));
    }

    private void printRank(LottoRank lottoRank, int rankCount) {
        String format = String.format("%d개 일치%s (%,d원) - %d개",
                lottoRank.getMatchedCount(),
                lottoRank.isMatchedBonus() ? ", 보너스 볼 일치" : "",
                lottoRank.getPrize(),
                rankCount);
        System.out.println(format);
    }

    public void printProfitRate(double profitRate) {
        System.out.println(String.format("총 수익률은 %.1f%%입니다.", profitRate));
    }
}

