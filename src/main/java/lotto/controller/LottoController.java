package lotto.controller;

import lotto.model.Lotto;
import lotto.model.LottoResult;
import lotto.model.LottoStore;
import lotto.view.InputValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {

    private final InputView inputView = new InputView(new InputValidator());
    private final OutputView outputView = new OutputView();

    public void run() {
        int money = inputView.insertMoney();
        LottoStore lottoStore = new LottoStore();
        List<Lotto> lottos = lottoStore.buyLottos(money);
        outputView.printLottos(lottos);

        Lotto winningLotto = inputView.collectLotto();
        int bonusNumber = inputView.collectBonus();

        LottoResult result = new LottoResult(winningLotto, bonusNumber);
        result.calculateResult(lottos);
        outputView.printResult(result);
    }
}