package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.enums.WinningRank;

public class OutputView {
    public static void printLottoNumbers(List<List<Integer>> lottos) {
        int count = lottos.size();
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");
        lottos.forEach(lotto -> System.out.println(lotto.stream().sorted().toList()));
    }

    public static void printResult(Map<WinningRank, Long> winningCount, String yield) {
        System.out.println();
        System.out.println("당첨 통계\n---");
        winningCount.entrySet().stream().filter(k -> k.getKey() != WinningRank.NONE).forEach((winning) -> {
            System.out.println(winning.getKey().getDescription() + " (" + winning.getKey().getPrizeFormat() + ") - "
                    + winning.getValue() + "개");
        });
        System.out.println("총 수익률은 " + yield + "%입니다.");
    }
}
