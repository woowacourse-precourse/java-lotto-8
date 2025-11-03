package lotto;

import lotto.domain.LottoMachine;
import lotto.domain.Statistics;
import lotto.domain.WinningNumbers;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class Application {


    public static void main(String[] args) {
        InputView inputView = new InputView();
        LottoMachine lottoMachine = new LottoMachine();
        OutputView outputView = new OutputView();
        Statistics statistics = new Statistics();
        try {
            int amount = inputView.readLottoCount();
            List<Lotto> lottoList = lottoMachine.generateLottos(amount);
            outputView.printMyLottos(lottoList);
            WinningNumbers winningNumbers = inputView.readWinningNumbersAndBonus();
            statistics.count(lottoList, winningNumbers);
            outputView.printStatistics(statistics.getRankCounts());
            double profitRate = statistics.getProfitRate(amount * 1000);
            outputView.printProfit(profitRate);
        } catch (IllegalArgumentException e) {System.out.println(e.getMessage());}
    }

}
