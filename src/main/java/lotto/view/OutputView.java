package lotto.view;

import lotto.domain.Lottos;
import lotto.domain.Money;
import lotto.domain.Rank;
import lotto.domain.Result;

import java.util.List;

public class OutputView {

    public void printPurchased(Lottos lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        lottos.getTickets().forEach(System.out::println);
    }

    public void printStatistics(Result result, Money money) {
        System.out.println("\n당첨 통계");
        System.out.println("---");
        List<Rank> displayOrder = Rank.getDisplayOrder();
        for (Rank rank : displayOrder) {
            System.out.println(rank.getDescription() + " - " + result.getCount(rank) + "개");
        }
        double rate = money.calculateRate(result.getTotalPrize());
        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }
}