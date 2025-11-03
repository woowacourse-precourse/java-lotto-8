package lotto.controller;

import lotto.view.InputView;
import lotto.domain.Lotto;

import java.util.List;
import java.util.Map;

public class LottoController {
    private InputView inputView = new InputView();
    private OutputView outputView = new OutputView();

    public void run() {
        int purchaseAmount = inputView.readPurchaseAmount();
        LottoStore lottoStore = new LottoStore(purchaseAmount);
        List<Lotto> ticket = lottoStore.publish();

        outputView.printLotto(ticket);

        List<Integer> winNum = inputView.readWinNum();
        int bonusNum = inputview.readBonusNum();

        Res res = new Res(winNum, bonusNum);
        Map<LottoRank, Integer> statistic = lottoResult.calculateStatistics(ticket);

        outputView.printStatistic(statistic);
        outputView.printProfitRate(lottoStore.getTotalAmount(), lottoRes.calculateProfit(statistic));
    }
}
