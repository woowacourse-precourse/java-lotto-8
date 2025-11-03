package lotto.view;

import lotto.domain.Lottos;
import lotto.domain.Rank;
import lotto.domain.Ranking;

public class OutputView {

    private static final String BUY_MESSAGE = "개를 구매헀습니다.";
    private static final String STATS = "당첨 통계";
    private static final String LINE_SEPARATOR = "---";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.%n";
    private static final String ERROR = "[ERROR] ";

    public void printLottos(Lottos lottos) {
        System.out.println();
        System.out.println(lottos.size() + BUY_MESSAGE);
        lottos.getLottos().forEach(lotto -> System.out.println(lotto.getNumbers()));
    }

    public void printRanking(Ranking ranking) {
        System.out.println();
        System.out.println(STATS);
        System.out.println(LINE_SEPARATOR);
        for (Rank r : Rank.viewOrder()) {
            String line = ranking.format(r);
            if (!line.isEmpty()) {
                System.out.println(line);
            }
        }
        System.out.printf(PROFIT_RATE_FORMAT, ranking.profitRate());
    }

    public void printError(String message) {
        System.out.println(ERROR + message);
    }
}
