package lotto.io;

import lotto.Application;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import lotto.service.LottoNumberService;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import camp.nextstep.edu.missionutils.test.NsTest;

import static org.assertj.core.api.Assertions.assertThat;

public class OutputViewTest extends NsTest {
    private static final String MESSAGE_PURCHASED_COUNT = "개를 구매했습니다.";
    private static final String MESSAGE_YIELD_FORMAT = "총 수익률은 %s입니다.";
    private static final String MESSAGE_STATISTICS_HEADER = "당첨 통계";
    private static final String MESSAGE_STATISTICS_SEPARATOR = "---";
    private static final String BRACKET_LEFT = "[";
    private static final String BRACKET_RIGHT = "]";
    private static final String YIELD_PERCENT_FORMAT = "%.2f%%";
    private static final int HEADER_LINE_INDEX = 0;
    private static final int START_INDEX = 1;

    private final OutputFormatter outputFormatter = new OutputFormatter();
    private final OutputView outputView = new OutputView();

    @ParameterizedTest
    @MethodSource("provideLottoBundles")
    @DisplayName("구매한 로또 목록을 포맷해서 출력하면 기대한 줄 형식으로 출력된다.")
    void lottoLines_printsAsExpected(LottoTickets lottoTickets, int expectedLines) {
        // given & when
        outputView.printLines(outputFormatter.toLottoLines(lottoTickets));
        String[] lines = output().split(System.lineSeparator());
        int ticketCount = lottoTickets.getTickets().size();
        // then
        assertThat(lines[HEADER_LINE_INDEX]).isEqualTo(ticketCount + MESSAGE_PURCHASED_COUNT);
        for (int i = START_INDEX; i < lines.length; i++) {
            assertThat(lines[i]).startsWith(BRACKET_LEFT).endsWith(BRACKET_RIGHT);
        }
        assertThat(lines.length).isEqualTo(expectedLines);
    }

    @ParameterizedTest
    @MethodSource("provideRankCounts")
    @DisplayName("당첨 통계를 포맷해서 출력하면 상금 높은 순서대로 출력된다.")
    void statisticsLines_printsInOrder(Map<Rank, Integer> counts) {
        // given
        List<String> expectedLines = buildExpectedStatisticsLines(counts);
        // when
        outputView.printLines(outputFormatter.toStatisticsLines(counts));
        String[] lines = output().split(System.lineSeparator());
        // then
        assertThat(lines.length).isEqualTo(expectedLines.size());
        for (int i = 0; i < expectedLines.size(); i++) {
            assertThat(lines[i]).isEqualTo(expectedLines.get(i));
        }
    }

    @ParameterizedTest
    @MethodSource("provideFormattedYields")
    @DisplayName("수익률을 포맷해서 출력하면 '총 수익률은 00.00%입니다.' 형식으로 출력된다.")
    void yieldLine_printsAsExpected(double calculatedYield) {
        // given
        String expectedPercent = String.format(YIELD_PERCENT_FORMAT, calculatedYield);
        String expectedLine = String.format(MESSAGE_YIELD_FORMAT, expectedPercent);
        // when
        String line = outputFormatter.toYieldLine(calculatedYield);
        outputView.printLine(line);
        // then
        assertThat(line).isEqualTo(expectedLine);
    }

    private static Stream<Arguments> provideFormattedYields() {
        return Stream.of(
                Arguments.of(2_000_000.00),
                Arguments.of(30_000.00),
                Arguments.of(1_500.00),
                Arguments.of(50.00),
                Arguments.of(5.00),
                Arguments.of(0.00),
                Arguments.of(1_756.94),
                Arguments.of(121_454.41),
                Arguments.of(578_864.76),
                Arguments.of(338_592.50)
        );
    }

    private static Stream<Arguments> provideLottoBundles() {
        LottoNumberService numberService = new LottoNumberService();
        return Stream.of(
                Arguments.of(numberService.generateRandomTickets(1), 2),
                Arguments.of(numberService.generateRandomTickets(2), 3),
                Arguments.of(numberService.generateRandomTickets(3), 4),
                Arguments.of(numberService.generateRandomTickets(4), 5),
                Arguments.of(numberService.generateRandomTickets(5), 6),
                Arguments.of(numberService.generateRandomTickets(6), 7),
                Arguments.of(numberService.generateRandomTickets(7), 8),
                Arguments.of(numberService.generateRandomTickets(8), 9),
                Arguments.of(numberService.generateRandomTickets(9), 10)
        );
    }

    private static Stream<Arguments> provideRankCounts() {
        return Stream.of(
                Arguments.of(createCounts(1, 0, 0, 0, 0, 0)),
                Arguments.of(createCounts(0, 1, 0, 0, 0, 0)),
                Arguments.of(createCounts(0, 0, 1, 0, 0, 0)),
                Arguments.of(createCounts(0, 0, 0, 1, 0, 0)),
                Arguments.of(createCounts(0, 0, 0, 0, 1, 0)),
                Arguments.of(createCounts(0, 0, 0, 0, 0, 0)),
                Arguments.of(createCounts(0, 1, 1, 2, 5, 0)),
                Arguments.of(createCounts(1, 2, 3, 4, 5, 0)),
                Arguments.of(createCounts(6, 5, 4, 3, 2, 0)),
                Arguments.of(createCounts(9, 9, 9, 9, 9, 0))
        );
    }

    private static Map<Rank, Integer> createCounts(
            int first, int second, int third, int fourth, int fifth, int miss
    ) {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        counts.put(Rank.FIRST, first);
        counts.put(Rank.SECOND, second);
        counts.put(Rank.THIRD, third);
        counts.put(Rank.FOURTH, fourth);
        counts.put(Rank.FIFTH, fifth);
        counts.put(Rank.MISS, miss);
        return counts;
    }

    private List<String> buildExpectedStatisticsLines(Map<Rank, Integer> counts) {
        List<String> lines = new ArrayList<>();
        lines.add(MESSAGE_STATISTICS_HEADER);
        lines.add(MESSAGE_STATISTICS_SEPARATOR);

        counts.entrySet().stream()
                .filter(entry -> entry.getKey().getMatchedCount() > 0)
                .sorted(Comparator
                        .comparingInt((Map.Entry<Rank, Integer> e) -> e.getKey().getReward())
                )
                .forEach(entry -> {
                    Rank rank = entry.getKey();
                    int count = entry.getValue();
                    if (rank == Rank.SECOND) {
                        lines.add(String.format(
                                "5개 일치, 보너스 볼 일치 (%,d원) - %d개",
                                rank.getReward(),
                                count
                        ));
                        return;
                    }
                    lines.add(String.format(
                            "%d개 일치 (%,d원) - %d개",
                            rank.getMatchedCount(),
                            rank.getReward(),
                            count
                    ));
                });

        return lines;
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
