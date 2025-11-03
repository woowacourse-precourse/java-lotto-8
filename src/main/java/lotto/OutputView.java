package lotto;

import java.util.List;

public class OutputView {

  public void printPurchaseAmountRequestMessage() {
    System.out.println("구입금액을 입력해 주세요.");
  }

  public void printWinningNumbersRequestMessage() {
    spacing();
    System.out.println("당첨 번호를 입력해 주세요.");
  }

  public void printBonusNumberRequestMessage() {
    spacing();
    System.out.println("보너스 번호를 입력해 주세요.");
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
    System.out.println(count + "개를 구매했습니다.");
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
    System.out.println("당첨 통계");
    divider();
  }

  private void printProfitRate(double profitRate) {
    System.out.println(String.format("총 수익률은 %.1f%%입니다.", profitRate));
  }

  private void printRankLine(Rank rank, WinningStatistics statistics) {
    int count = statistics.getResults().get(rank);
    if (rank == Rank.SECOND) {
      System.out.println(
          String.format("5개 일치, 보너스 볼 일치 (%,d원) - %d개", rank.getPrize(), count));
      return;
    }

    System.out.println(
        String.format("%d개 일치 (%,d원) - %d개", rank.getMatchCount(), rank.getPrize(), count));
  }

  private void spacing() {
    System.out.println();
  }

  private void divider() {
    System.out.println("---");
  }
}
