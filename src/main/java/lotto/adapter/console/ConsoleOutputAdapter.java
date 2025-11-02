package lotto.adapter.console;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import lotto.domain.model.Lotto;
import lotto.domain.model.Rank;
import lotto.port.output.OutputPort;

public final class ConsoleOutputAdapter implements OutputPort {
    private static final String ERROR_PREFIX = "[ERROR] ";
    private static final String MSG_PURCHASED = "개를 구매했습니다.";
    private static final String MSG_STATS_HEADER = "당첨 통계";
    private static final String MSG_DIVIDER = "---";
    private static final String YIELD_FMT = "총 수익률은 %s%%입니다.%n";

    private static final Rank[] OUTPUT_ORDER = {
            Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST
    };
    private static final Map<Rank, String> LABEL = new EnumMap<>(Rank.class);

    static {
        LABEL.put(Rank.FIFTH, "3개 일치");
        LABEL.put(Rank.FOURTH, "4개 일치");
        LABEL.put(Rank.THIRD, "5개 일치");
        LABEL.put(Rank.SECOND, "5개 일치, 보너스 볼 일치");
        LABEL.put(Rank.FIRST, "6개 일치");
    }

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
        System.out.println(count + MSG_PURCHASED);
        final String lines = Objects.requireNonNull(tickets, "tickets must not be null")
                .stream()
                .map(Lotto::numbersView)
                .map(Object::toString)
                .collect(Collectors.joining(System.lineSeparator()));

        if (!lines.isEmpty()) {
            System.out.println(lines);
        }
    }

    @Override
    public void printStatisticsHeader() {
        System.out.println(MSG_STATS_HEADER);
        System.out.println(MSG_DIVIDER);
    }

    @Override
    public void printStatistics(Map<Rank, Integer> counts, BigDecimal yieldPercent) {
        for (Rank r : OUTPUT_ORDER) {
            int n = counts.getOrDefault(r, 0);
            System.out.printf("%s (%s원) - %d개%n", LABEL.get(r), won(r.prize()), n);
        }
        System.out.printf(YIELD_FMT, yieldPercent.toPlainString());
    }

    private String won(long amount) {
        return WON.format(amount);
    }
}
