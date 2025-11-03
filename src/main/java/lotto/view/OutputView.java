package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoWinningStatistics;
import lotto.domain.Lottos;
import lotto.domain.Rank;

import java.util.Map;
import java.util.stream.Collectors;

public class OutputView {

    private static final String WINNING_STATISTICS_HEADER = "당첨 통계";
    private static final String WINNING_STATISTICS_SEPARATOR = "---";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";
    private static final String LOTTO_COUNT_FORMAT = "%d개를 구매했습니다.";
    private static final String RANK_STATISTICS_FORMAT = "%s - %d개";

    /**
     * 구매한 로또 개수와 번호를 출력한다.
     *
     * @param lottos 구매한 로또들
     */
    public static void printLottos(Lottos lottos) {
        printNewLine();

        System.out.printf(LOTTO_COUNT_FORMAT + "%n", lottos.size());

        for (Lotto lotto : lottos.getLottos()) {
            printLotto(lotto);
        }
    }

    /**
     * 로또 한 장의 번호를 오름차순으로 정렬하여 보여준다.
     *
     * @param lotto 출력할 로또
     */
    private static void printLotto(Lotto lotto) {
        String sortedLottoNumbers = lotto.getLottoNumbers().stream()
                                         .sorted()
                                         .map(String::valueOf)
                                         .collect(Collectors.joining(", ", "[", "]"));
        System.out.println(sortedLottoNumbers);
    }

    /**
     * 당첨 통계와 총 수익률을 출력한다.
     *
     * @param winningStatistics 당첨 통계
     */
    public static void printWinningResult(LottoWinningStatistics winningStatistics, int purchasedMoney) {
        printWinningStatisticsHeader();

        printWinningStatistics(winningStatistics.getStatistics());

        printProfitRate(winningStatistics.calculateProfitRate(purchasedMoney));
    }

    /**
     * 당첨 통계 헤더를 출력한다.
     */
    private static void printWinningStatisticsHeader() {
        printNewLine();

        System.out.println(WINNING_STATISTICS_HEADER);
        System.out.println(WINNING_STATISTICS_SEPARATOR);
    }

    /**
     * 당첨 통계를 5등부터 1등까지 출력한다.
     *
     * @param winningStatistics 등수별 당첨 개수
     */
    private static void printWinningStatistics(Map<Rank, Integer> winningStatistics) {
        Rank[] displayOrder = {Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST};

        for (Rank rank : displayOrder) {
            printRankStatistics(rank, winningStatistics);
        }
    }

    /**
     * 특정 등수의 당첨 통계를 출력한다.
     *
     * @param rank              등수
     * @param winningStatistics 등수별 당첨 개수
     */
    private static void printRankStatistics(Rank rank, Map<Rank, Integer> winningStatistics) {
        int count = winningStatistics.getOrDefault(rank, 0);
        System.out.printf(RANK_STATISTICS_FORMAT + "%n", rank.getDescription(), count);
    }

    /**
     * 수익률을 출력한다.
     *
     * @param profitRate 수익률 (백분율)
     */
    private static void printProfitRate(double profitRate) {
        System.out.printf(PROFIT_RATE_FORMAT + "%n", profitRate);
    }

    /**
     * 새로운 빈 줄을 출력하여 줄바꿈을 한다.
     */
    private static void printNewLine() {
        System.out.println();
    }

    /**
     * 오류 메시지를 출력한다.
     *
     * @param errorMessage 에러 메시지
     */
    public static void printError(String errorMessage) {
        System.out.println(errorMessage);
    }
}
