package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoStatistics;
import lotto.domain.WinningLotto;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(){
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run(){
        int price = inputView.readPurchasePrice();
        LottoGenerator lottoGenerator = new LottoGenerator(price / 1000);
        List<Lotto> lottoNumbers = lottoGenerator.getLottoNumbers();

        outputView.printPurchaseLottoList(lottoGenerator);

        List<Integer> winningNumbers = inputView.readWinningNumbers();
        int bonusNumber = inputView.readBonusNumber();
        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        LottoStatistics stats = new LottoStatistics(lottoNumbers, winningLotto);

        outputView.printWinningResult(stats, price);
    }
}
