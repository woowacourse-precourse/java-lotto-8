package lotto.common.snapshot;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lotto.model.Rank;

public record Statistics(Map<Rank, Long> lottoSnapshot, BigDecimal yield) {
    private static final Map<Rank, String> LABEL = Map.of(
            Rank.FIRST, "6개 일치",
            Rank.SECOND, "5개 일치, 보너스 볼 일치",
            Rank.THIRD, "5개 일치",
            Rank.FOURTH, "4개 일치",
            Rank.FIFTH, "3개 일치"
    );

    private static final List<Rank> ORDER = List.of(
            Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST
    );

    public Statistics {
        lottoSnapshot = Map.copyOf(lottoSnapshot);
    }

    public String formattedSummary() {
        String lines = ORDER.stream()
                .map(rank -> formatLine(rank, lottoSnapshot.getOrDefault(rank, 0L)))
                .collect(Collectors.joining("\n"));

        return lines + "\n" + "총 수익률은 " + String.format("%.1f", yield.doubleValue()) + "%입니다.";
    }

    private String formatLine(Rank rank, long count) {
        String label = LABEL.get(rank);
        String prize = String.format("%,d", rank.prize());
        return "%s (%s원) - %d개".formatted(label, prize, count);
    }
}
