package lotto.controller;

import java.math.BigDecimal;
import java.util.Map;
import lotto.view.OutputView;
import lotto.domain.Result;

public class OutputController {

    private OutputView outputView = new OutputView();

    public OutputController(){
    }

    public void displayPurchase (int ticketCount){
        outputView.printPurchase(ticketCount);
    }

    public void displayStatics (){
        outputView.printStatistics();

    }

    public void displayStatsDetails (Map<Result,Integer> rankCount){
        outputView.printStatsDetails(rankCount);

    }

    public void displayProfitRate (BigDecimal profitRate){
        outputView.printProfitRate(profitRate);

    }
}
