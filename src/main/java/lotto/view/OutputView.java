package lotto.view;

import static lotto.view.InputMessage.REQUEST_BONUS_NUMBER;
import static lotto.view.InputMessage.REQUEST_PURCHASE_AMOUNT;
import static lotto.view.InputMessage.REQUEST_WINNING_NUMBERS;

import java.util.List;
import lotto.domain.LottoRank;
import lotto.domain.LottoResult;
import lotto.domain.Money;
import lotto.domain.ProfitRate;
public class OutputView implements LottoPrinter, StatisticPrinter {

    public void printPurchaseAmountMessage() {
        System.out.println(REQUEST_PURCHASE_AMOUNT);
    }

    public void printWinningNumbersMessage() {
        System.out.println(REQUEST_WINNING_NUMBERS);
    }

    public void printBonusNumberMessage() {
        System.out.println(REQUEST_BONUS_NUMBER);
    }

    @Override
    public void printPurchaseCount(int count) {
        System.out.println();
        System.out.println(OutputMessage.PURCHASE_COUNT.format(count));
    }

    @Override
    public void print(List<Integer> sortedNumbers) {
        System.out.println(sortedNumbers);
    }

    @Override
    public void printEmptyLine() {
        System.out.println();
    }

    public void printWinningStatistics(LottoResult result, Money money) {
        System.out.println();
        System.out.println(OutputMessage.STATISTICS_HEADER.getMessage());
        printRankStatistics(result);
        printProfitRate(result.calculateProfitRate(money));
    }

    private void printRankStatistics(LottoResult result) {
        printRank(LottoRank.FIFTH, result);
        printRank(LottoRank.FOURTH, result);
        printRank(LottoRank.THIRD, result);
        printRank(LottoRank.SECOND, result);
        printRank(LottoRank.FIRST, result);
    }

    private void printRank(LottoRank rank, LottoResult result) {
        int count = result.getCountByRank(rank);

        if (rank == LottoRank.SECOND) {
            printSecondPlace(rank, count);
            return;
        }

        printNormalRank(rank, count);
    }

    private void printSecondPlace(LottoRank rank, int count) {
        System.out.println(OutputMessage.MATCH_WITH_BONUS.format(
                rank.getFormattedPrizeMoney(),
                count
        ));
    }

    private void printNormalRank(LottoRank rank, int count) {
        System.out.println(OutputMessage.MATCH_COUNT_FORMAT.format(
                rank.getMatchCountForDisplay(),
                rank.getFormattedPrizeMoney(),
                count
        ));
    }

    public void printProfitRate(ProfitRate rate) {
        System.out.println(OutputMessage.PROFIT_RATE.format(rate.toFormattedString()));
    }
}
