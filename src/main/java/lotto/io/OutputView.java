package lotto.io;

import java.util.Arrays;
import java.util.List;

public class OutputView {
    private static final String MESSAGE_PURCHASED_COUNT = "%d개를 구매했습니다.";
    private static final String MESSAGE_STATISTICS_HEADER = "당첨 통계";
    private static final String MESSAGE_STATISTICS_SEPARATOR = "---";
    private static final String MATCH_LINE_FORMAT = "%d개 일치 (%,d원) - %d개";
    private static final String MESSAGE_YIELD = "총 수익률은 %s입니다.";


    public OutputView() {
    }

    public void printLine(String line) {
            System.out.println(line);
    }

    public void printLines(String ... lines) {
        Arrays.stream(lines).forEach(this::printLine);
    }

    public void printLines(List<String> lines) {
        lines.forEach(this::printLine);
    }

    public void printLines(List<String> lines, String ... line) {
        printLines(lines);
        printLines(line);
    }

    public void printStatisticsHeader() {
        System.out.println();
        System.out.println(MESSAGE_STATISTICS_HEADER);
        System.out.println(MESSAGE_STATISTICS_SEPARATOR);
    }
}
