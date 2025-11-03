package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;
import lotto.util.LottoConverter;

import java.util.List;
import java.util.Map;

public class OutputView {

    public void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            printLottoNumbers(lotto);
        }
    }

    public void printError(String message) {
        System.out.println(message);
    }

    public void printStatistics(LottoResult result) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        Map<Rank, Integer> statistics = result.getStatistics();

        for (Rank rank : Rank.getRanksForStatistics()) {
            String message = formatStatisticsMessage(rank, statistics.get(rank));
            System.out.println(message);
        }
    }

    private String formatStatisticsMessage(Rank rank, int count) {
        String prize = LottoConverter.formatPrize(rank.getPrizeMoney());
        return String.format("%s (%s원) - %d개", rank.getMessage(), prize, count);
    }

    public void printProfitRate(double rate) {
        String formattedRate = LottoConverter.formatProfitRate(rate);
        System.out.println("총 수익률은 " + formattedRate + "%입니다.");
    }

    private void printLottoNumbers(Lotto lotto) {
        String numbers = LottoConverter.integerListToString(lotto.getNumbers());
        System.out.println("[" + numbers + "]");
    }
}
