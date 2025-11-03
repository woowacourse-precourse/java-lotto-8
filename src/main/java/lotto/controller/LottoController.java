package lotto.controller;

import lotto.view.*;
import lotto.domain.*;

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
        int bonusNum = inputView.readBonusNum();

        LottoResult res = new LottoResult(winNum, bonusNum);
        Map<LottoRank, Integer> statistic = res.calculateStatistic(ticket);

        outputView.printStatistic(statistic);
        outputView.printProfitRate(lottoStore.getTotalAmount(), res.calculateProfit(statistic));
    }
}
