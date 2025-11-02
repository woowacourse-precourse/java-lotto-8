package lotto.io;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import lotto.Application;
import lotto.domain.Lotto;
import lotto.domain.LottoBundle;
import lotto.domain.Rank;
import lotto.domain.generator.RandomNumberGenerator;
import lotto.service.LottoGenerateService;
import lotto.service.LottoSettlementService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import camp.nextstep.edu.missionutils.test.NsTest;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;


public class OutputViewTest extends NsTest {
    private static final String MESSAGE_PURCHASED_COUNT = "개를 구매했습니다.";
    private static final String MESSAGE_YIELD_FORMAT = "총 수익률은 %s입니다.";
    private static final String MESSAGE_STATISTICS_HEADER = "당첨 통계";
    private static final String MESSAGE_STATISTICS_SEPARATOR = "---";
    private static final String BRACKET_LEFT = "[";
    private static final String BRACKET_RIGHT = "]";
    private static final String YIELD_PERCENT_FORMAT = "%.1f%%";
    private static final int PERCENT_CONVERSION = 100;  // 1 → 100%
    private static final double DECIMAL_PRECISION = 100.0;   // 소수점 둘째 자리까지 표시용
    private static final int HEADER_LINE_INDEX = 0;
    private static final int FIRST_LOTTO_LINE_INDEX = 1;
    private static final int SEPARATOR_LINE_INDEX = 1;
    private static final int FIRST_STATISTICS_LINE_INDEX = 2;

    private final OutputFormatter outputFormatter = new OutputFormatter();
    private final OutputView outputView = new OutputView();

    @ParameterizedTest
    @MethodSource("provideLottoBundles")
    @DisplayName("구매한 로또 목록을 포맷해서 출력하면 기대한 줄 형식으로 출력된다.")
    void lottoLines_printsAsExpected(LottoBundle lottoBundle, int expectedLines) {
        // given & when
        outputView.printLines(outputFormatter.toLottoLines(lottoBundle));
        String[] lines = output().split(System.lineSeparator());
        int totalLines = lines.length;
        // then
        assertThat(lines[HEADER_LINE_INDEX]).isEqualTo(totalLines + MESSAGE_PURCHASED_COUNT);
        for (int i = FIRST_LOTTO_LINE_INDEX; i <= totalLines; i++) {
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
    @MethodSource("provideCalculateYield")
    @DisplayName("수익률을 포맷해서 출력하면 '총 수익률은 00.0%입니다.' 형식으로 출력된다.")
    void yieldLine_printsAsExpected(long purchaseAmount, long totalRewards, double expectedYield) {
        // given
        String line = outputFormatter.toYieldLine(expectedYield);
        String formattedYieldPercent = String.format(YIELD_PERCENT_FORMAT,
                Math.round(((double) totalRewards / purchaseAmount) * PERCENT_CONVERSION) / DECIMAL_PRECISION);
        String expectedOutputLine = String.format(MESSAGE_YIELD_FORMAT, formattedYieldPercent);
        // when
        outputView.printLine(line);
        // then
        assertThat(line).isEqualTo(expectedOutputLine);
    }

    private static Stream<Arguments> provideLottoBundles() {
        LottoGenerateService generateService = new LottoGenerateService(new RandomNumberGenerator());
        return Stream.of(
                Arguments.of(generateService.generateLottoBundle(1), 2),
                Arguments.of(generateService.generateLottoBundle(2), 3),
                Arguments.of(generateService.generateLottoBundle(3), 4),
                Arguments.of(generateService.generateLottoBundle(4), 5),
                Arguments.of(generateService.generateLottoBundle(5), 6),
                Arguments.of(generateService.generateLottoBundle(6), 7),
                Arguments.of(generateService.generateLottoBundle(7), 8),
                Arguments.of(generateService.generateLottoBundle(8), 9),
                Arguments.of(generateService.generateLottoBundle(9), 10)
        );
    }

    private static Stream<Arguments> provideCalculateYield() {
        return Stream.of(
                Arguments.of(1_000L, 2_000_000_000L, 2_000_000.0),
                Arguments.of(1_000L, 30_000_000L, 30_000.0),
                Arguments.of(1_000L, 1_500_000L, 1_500.0),
                Arguments.of(1_000L, 50_000L, 50.0),
                Arguments.of(1_000L, 5_000L, 5.0),
                Arguments.of(1_000L, 0, 0.0),
                Arguments.of(18_000L, 31_625_000L, 1_756.94),
                Arguments.of(17_000L, 2_064_725_000L, 121_454.41),
                Arguments.of(21_000L, 12_156_160_000L, 578_864.76),
                Arguments.of(54_000L, 18_283_995_000L, 338_592.50)
        );
    }

    private static Stream<Arguments> provideRankCounts() {
        return Stream.of(
                Arguments.of(createCounts(1, 0, 0, 0, 0, 0), 2_000_000_000L),
                Arguments.of(createCounts(0, 1, 0, 0, 0, 0), 30_000_000L),
                Arguments.of(createCounts(0, 0, 1, 0, 0, 0), 1_500_000L),
                Arguments.of(createCounts(0, 0, 0, 1, 0, 0), 50_000L),
                Arguments.of(createCounts(0, 0, 0, 0, 1, 0), 5_000L),
                Arguments.of(createCounts(0, 0, 0, 0, 0, 0), 0L),
                Arguments.of(createCounts(0, 1, 1, 2, 5, 0), 31_625_000L),
                Arguments.of(createCounts(1, 2, 3, 4, 5, 0), 2_064_725_000L),
                Arguments.of(createCounts(6, 5, 4, 3, 2, 0), 12_156_160_000L),
                Arguments.of(createCounts(9, 9, 9, 9, 9, 0), 18_283_995_000L)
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
                        .reversed()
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
