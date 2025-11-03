package lotto.view.output;

import static lotto.constant.Message.Error.ERROR_PREFIX;
import static lotto.constant.Message.Output.PROFIT_RATE_MESSAGE_FORMAT;
import static lotto.constant.Message.Output.PURCHASE_MESSAGE_FORMAT;
import static lotto.constant.Message.Output.RANK_MATCH_RESULT_MESSAGE_FORMAT;
import static lotto.constant.Message.Output.STATISTICS_HEADER;

import java.util.Arrays;
import java.util.Comparator;
import lotto.domain.LottosStatistic;
import lotto.domain.Money;
import lotto.domain.ProfitRate;
import lotto.domain.PurchasedLottos;
import lotto.domain.Rank;
import lotto.formatter.LottoFormatter;

public class ConsoleOutputView implements OutputView {

    @Override
    public void printPurchasedLottos(PurchasedLottos purchasedLottos) {
        printPurchasedLottoCount(purchasedLottos);
        printLottoNumbers(purchasedLottos);
    }

    private void printPurchasedLottoCount(PurchasedLottos purchasedLottos) {
        System.out.printf(PURCHASE_MESSAGE_FORMAT, purchasedLottos.size());
    }

    private void printLottoNumbers(PurchasedLottos purchasedLottos) {
        purchasedLottos.getLottos()
                .forEach(lotto -> System.out.println(LottoFormatter.format(lotto)));
    }

    @Override
    public void printErrorMessage(String message) {
        System.out.println(ERROR_PREFIX + message);
    }

    @Override
    public void printStatistics(LottosStatistic statistic, Money spentMoney) {
        printStatisticsHeader();
        printRankStatistics(statistic);
        printProfitRate(statistic.calculateProfitRate(spentMoney));
    }

    private void printStatisticsHeader() {
        System.out.println(STATISTICS_HEADER);
    }

    private void printRankStatistics(LottosStatistic statistic) {
        Arrays.stream(Rank.values())
                .filter(Rank::isWinning)
                .sorted(Comparator // 등수 오름차순 출력
                        .comparingInt(Rank::matchCount)
                        .thenComparing(Rank::bonusMatch))
                .forEach(rank -> printMatchResult(rank, statistic.getCount(rank)));
    }

    private void printMatchResult(Rank rank, int count) {
        System.out.printf(RANK_MATCH_RESULT_MESSAGE_FORMAT, rank.description(), rank.prize(), count);
    }

    private void printProfitRate(ProfitRate profitRate) {
        System.out.printf(PROFIT_RATE_MESSAGE_FORMAT, profitRate);
    }
}
