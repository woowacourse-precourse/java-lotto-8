package lotto.view;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Rank;
import lotto.domain.Ranking;

public class OutputView {

    private static final String BUY_MESSAGE = "개를 구매했습니다.";
    private static final String STATS = "당첨 통계";
    private static final String LINE_SEPARATOR = "---";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.%n";

    public void printLottos(Lottos lottos) {
        System.out.println();
        System.out.println(lottos.size() + BUY_MESSAGE);
        for (Lotto lotto : lottos.getLottos()) {
            List<Integer> numbers = new ArrayList<>(lotto.getNumbers());
            Collections.sort(numbers);                    // 여기서만 정렬
            System.out.println(numbers);
        }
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
        System.out.println(message);
    }
}
