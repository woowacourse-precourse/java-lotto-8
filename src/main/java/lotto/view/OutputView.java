package lotto.view;

import java.text.NumberFormat;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Rule;

public class OutputView {
    public void writeLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void writeError(String errorMessage) {
        System.out.println(errorMessage);
    }

    public void writeResult(Map<Rule, Integer> result) {
        NumberFormat formatter = NumberFormat.getInstance();

        System.out.println("\n당첨 통계");
        System.out.println("---");

        List<Rule> rulesToPrint = List.of(Rule.FIFTH, Rule.FOURTH, Rule.THIRD, Rule.SECOND, Rule.FIRST);
        for (Rule rule : rulesToPrint) {
            String description = rule.getDescription();
            String prizeMoney = formatter.format(rule.getPrizeMoney());
            int count = result.getOrDefault(rule, 0);
            System.out.printf("%s (%s원) - %d개\n", description, prizeMoney, count);
        }
    }

    public void writeProfitRate(double profitRate) {
        System.out.printf("총 수익률은 %.1f%%입니다.\n", profitRate);
    }
}
