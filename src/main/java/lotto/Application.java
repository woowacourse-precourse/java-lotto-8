package lotto;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoRank;
import lotto.domain.ResultCalculator;
import lotto.domain.WinningLotto;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoMachine lottoMachine = new LottoMachine();
        ResultCalculator resultCalculator = new ResultCalculator();

        int money = inputView.readPurchasePrice();
        List<Lotto> lottos = lottoMachine.purchaseLottos(money);
        outputView.printPurchasedLottos(lottos);

        WinningLotto winningLotto = inputView.readWinningLotto();

        Map<LottoRank, Integer> statistics = resultCalculator.getStatistics(lottos, winningLotto);
        double profitRate = resultCalculator.getProfitRate(statistics, money);

        outputView.printLotteryStatistics(statistics, profitRate);
    }
}