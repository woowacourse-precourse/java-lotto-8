package lotto.adapter.console;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import lotto.domain.model.Lotto;
import lotto.domain.model.Rank;
import lotto.port.output.OutputPort;

public final class ConsoleOutputAdapter implements OutputPort {
    private static final String ERROR_PREFIX = "[ERROR] ";
    private static final NumberFormat WON = NumberFormat.getInstance(Locale.KOREA);

    @Override
    public void printPrompt(String message) {
        System.out.println(message);
    }

    @Override
    public void printError(String message) {
        System.out.println(ERROR_PREFIX + message);
    }

    @Override
    public void printPurchaseResult(int count, List<Lotto> tickets) {
        System.out.println(count + "개를 구매했습니다.");
        for (Lotto t : tickets) {
            System.out.println(t.numbersView());
        }
    }

    @Override
    public void printStatisticsHeader() {
        System.out.println("당첨 통계");
        System.out.println("---");
    }

    @Override
    public void printStatistics(Map<Rank, Integer> counts, BigDecimal yieldPercent) {
        // 출력 순서: 3개 → 4개 → 5개 → 5개+보너스 → 6개
        System.out.printf("3개 일치 (%s원) - %d개%n", won(5_000), counts.getOrDefault(Rank.FIFTH, 0));
        System.out.printf("4개 일치 (%s원) - %d개%n", won(50_000), counts.getOrDefault(Rank.FOURTH, 0));
        System.out.printf("5개 일치 (%s원) - %d개%n", won(1_500_000), counts.getOrDefault(Rank.THIRD, 0));
        System.out.printf("5개 일치, 보너스 볼 일치 (%s원) - %d개%n",
                won(30_000_000), counts.getOrDefault(Rank.SECOND, 0));
        System.out.printf("6개 일치 (%s원) - %d개%n", won(2_000_000_000), counts.getOrDefault(Rank.FIRST, 0));
        System.out.printf("총 수익률은 %s%%입니다.%n", yieldPercent.toPlainString());
    }

    private String won(long amount) {
        return WON.format(amount);
    }
}
