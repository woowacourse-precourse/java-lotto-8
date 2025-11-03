package lotto.controller;

import lotto.model.*;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class LottoController {
    public void run(){

        int purchaseAmount =InputView.readPurchaseAmount();
        int purchaseNum =OutputView.printPurchaseNum(purchaseAmount);

        LottoGenerator generator = new RandomLottoGenerator();
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < purchaseNum; i++) {
            lottos.add(generator.generate());
        }

        OutputView.printLottos(lottos);

        Lotto winNumbers =InputView.readWinNumbers();
        int bonusNum=InputView.readBonusNumber();

        WinningLotto winningLotto = new WinningLotto(winNumbers, bonusNum);

        LottoStatistics statistics =new LottoStatistics();
        for (Lotto lotto : lottos) {
            Rank rankNum = winningLotto.match(lotto);
            statistics.add(rankNum);
        }


        OutputView.printWinResults(statistics);
        OutputView.printRevenueRate(purchaseAmount,statistics);

    }
}
