package lotto.io;

import lotto.domain.Lotto;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OutputFormatter {
    private static final String MESSAGE_PURCHASED_COUNT_FORMAT = "%d개를 구매했습니다.";
    private static final String MESSAGE_STATISTICS_HEADER = "당첨 통계";
    private static final String MESSAGE_STATISTICS_SEPARATOR = "---";
    private static final String MESSAGE_MATCH_FORMAT = "%d개 일치 (%,d원) - %d개";
    private static final String MESSAGE_MATCH_WITH_BONUS_FORMAT = "5개 일치, 보너스 볼 일치 (%,d원) - %d개";
    private static final String MESSAGE_YIELD_FORMAT = "총 수익률은 %s입니다.";
    private static final String JOIN_DELIMITER = ", ";
    private static final String BRACKET_LEFT = "[";
    private static final String BRACKET_RIGHT = "]";
    private static final String YIELD_PERCENT_FORMAT = "%.1f%%";
    private static final int NO_MATCHED_COUNT = 0;

    public List<String> toLottoLines(LottoTickets lottoTickets) {
        return toLottoLines(lottoTickets.getTickets());
    }

    public List<String> toLottoLines(List<Lotto> tickets) {
        List<String> lines = new ArrayList<>();
        lines.add(String.format(MESSAGE_PURCHASED_COUNT_FORMAT, tickets.size()));
        tickets.forEach(lotto ->
                lines.add(lotto.getNumbers().stream()
                        .map(String::valueOf)
                        .collect(Collectors.joining(JOIN_DELIMITER, BRACKET_LEFT, BRACKET_RIGHT))
                )
        );
        return lines;
    }

    public List<String> toStatisticsLines(Map<Rank, Integer> counts) {
        List<String> lines = new ArrayList<>();
        lines.add(MESSAGE_STATISTICS_HEADER);
        lines.add(MESSAGE_STATISTICS_SEPARATOR);

        counts.entrySet().stream()
                .filter(entry -> entry.getKey().getMatchedCount() > NO_MATCHED_COUNT)
                .sorted(Comparator
                        .comparingInt((Map.Entry<Rank, Integer> e) -> e.getKey().getReward())
                )
                .forEach(entry -> {
                    Rank rank = entry.getKey();
                    int count = entry.getValue();
                    if (rank == Rank.SECOND) {
                        lines.add(String.format(
                                MESSAGE_MATCH_WITH_BONUS_FORMAT,
                                rank.getReward(),
                                count
                        ));
                        return;
                    }
                    lines.add(String.format(
                            MESSAGE_MATCH_FORMAT,
                            rank.getMatchedCount(),
                            rank.getReward(),
                            count
                    ));
                });

        return lines;
    }

    public String toYieldLine(double yield) {
        String percent = String.format(YIELD_PERCENT_FORMAT, yield);
        return String.format(MESSAGE_YIELD_FORMAT, percent);
    }

    public String toYieldLine(String yield) {
        return String.format(MESSAGE_YIELD_FORMAT, yield);
    }
}
