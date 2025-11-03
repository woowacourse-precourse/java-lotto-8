package lotto;

import java.util.List;

import lotto.constants.OutputMessages;

public class OutputView {

  public void printPurchaseAmountRequestMessage() {
    System.out.println(OutputMessages.REQUEST_PURCHASE_AMOUNT);
  }

  public void printWinningNumbersRequestMessage() {
    spacing();
    System.out.println(OutputMessages.REQUEST_WINNING_NUMBERS);
  }

  public void printBonusNumberRequestMessage() {
    spacing();
    System.out.println(OutputMessages.REQUEST_BONUS_NUMBER);
  }

  public void printPurchasedLottos(List<Lotto> lottos) {
    spacing();
    printPurchaseCount(lottos.size());
    printLottos(lottos);
  }

  public void printStatistics(WinningStatistics statistics) {
    printStatisticsHeader();

    printRankLine(Rank.FIFTH, statistics);
    printRankLine(Rank.FOURTH, statistics);
    printRankLine(Rank.THIRD, statistics);
    printRankLine(Rank.SECOND, statistics);
    printRankLine(Rank.FIRST, statistics);

    printProfitRate(statistics.getProfitRate());
  }

  public void printErrorMessage(String message) {
    System.out.println(message);
  }

  private void printPurchaseCount(int count) {
    System.out.println(String.format(OutputMessages.PURCHASED_COUNT_FORMAT, count));
  }

  private void printLottos(List<Lotto> lottos) {
    lottos.forEach(lotto -> System.out.println(formatLottoNumbers(lotto)));
  }

  private String formatLottoNumbers(Lotto lotto) {
    return lotto.getNumbers().stream()
        .sorted()
        .toList()
        .toString();
  }

  private void printStatisticsHeader() {
    spacing();
    System.out.println(OutputMessages.STATISTICS_HEADER);
    System.out.println(OutputMessages.STATISTICS_DIVIDER);
  }

  private void printProfitRate(double profitRate) {
    System.out.println(String.format(OutputMessages.PROFIT_RATE_FORMAT, profitRate));
  }

  private void printRankLine(Rank rank, WinningStatistics statistics) {
    int count = statistics.getResults().get(rank);
    if (rank == Rank.SECOND) {
      System.out.println(
          String.format(OutputMessages.MATCH_WITH_BONUS_FORMAT, rank.getPrize(), count));
      return;
    }

    System.out.println(
        String.format(OutputMessages.MATCH_FORMAT, rank.getMatchCount(), rank.getPrize(), count));
  }

  private void spacing() {
    System.out.println();
  }
}
