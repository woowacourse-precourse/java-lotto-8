package lotto;

import lotto.domain.Lotto;
import lotto.domain.Money;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.service.LottoMachine;
import lotto.service.ResultCalculator;
import lotto.support.InputView;
import lotto.support.OutputView;

import java.util.List;
import java.util.Map;

public class Application {
    public static void main(String[] args) {
        try {
            int purchaseMoney = InputView.readPurchaseMoney();
            int lottoCount = purchaseMoney / 1000;

            LottoMachine machine = new LottoMachine();
            List<Lotto> lottos = machine.publish(lottoCount);

            OutputView.printPurChaseCount(lottoCount);
            OutputView.printLottos(lottos);

            WinningNumbers winningNumbers = InputView.readWinningNums();

            ResultCalculator calculator = new ResultCalculator();
            Map<Rank, Integer> stats = calculator.calculate(lottos, winningNumbers);
            long totalPrize = calculator.totalPrize(stats);

            OutputView.printStatistics(stats);

            String rateStr = Money.calculateRate(totalPrize, purchaseMoney);
            OutputView.printRate(rateStr);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
