package lotto.view;

import java.math.BigDecimal;
import java.util.Map;
import lotto.domain.Constants;
import lotto.domain.Result;

public class OutputView {

    public void printPurchase(int ticketCount) {
        System.out.println("\n" + ticketCount + Constants.outputMessage1);

    }

    public void printStatistics() {
        System.out.println("\n" + Constants.outputMessage2);
        System.out.println(Constants.outputMessage3);


    }
    public void printStatsDetails(Map<Result,Integer> rankCount) {
        for (Result result : Result.values()) {
            if (result == Result.NONE) {
                continue;
            }
            System.out.println(result.getDescription() + rankCount.get(result) + "개");
        }
    }

    public void printProfitRate(BigDecimal profitRate) {
        System.out.println(Constants.outputMessage4 + profitRate + Constants.outputMessage5);
    }


}
