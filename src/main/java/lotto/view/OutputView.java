package lotto.view;

public final class OutputView {

    private static final String PURCHASED_COUNT_MESSAGE = "%d개를 구매했습니다.";
    private static final String STATISTICS_HEADER = "당첨 통계\n---";
    private static final String YIELD_MESSAGE = "총 수익률은 %.1f%%입니다.%n";

    public void printPurchasedCount(int count) {
        System.out.printf(PURCHASED_COUNT_MESSAGE + "%n", count);
    }

    public void printStatistics() {
        System.out.println(STATISTICS_HEADER);
    }

    public void printYields(double yield) {
        System.out.printf(YIELD_MESSAGE, yield);
    }
}
