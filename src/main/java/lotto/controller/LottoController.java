package lotto.controller;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.Money;
import lotto.domain.WinningNumber;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoService lottoService = new LottoService();

    public void run() {
        Money money = inputView.inputMoney();

        List<Lotto> lottos = lottoService.buyLotto(money);
        outputView.printBoughtLotto(lottos);

        WinningNumber winningNumber = inputView.inputWinningAndBonusNumber();

        Map<LottoRank, Integer> result = lottoService.winnerConfirm(lottos, winningNumber);
        String yield = lottoService.calculateYield(result, money);

        outputView.printStats(result, yield);
    }
}
