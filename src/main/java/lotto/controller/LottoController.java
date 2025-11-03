package lotto.controller;

import lotto.domain.*;
import lotto.dto.LottoDto;
import lotto.mapper.LottoMapper;
import lotto.utils.RetryHandler;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottosGenerator lottosGenerator;

    public LottoController(InputView inputView, OutputView outputView, LottosGenerator lottosGenerator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottosGenerator = lottosGenerator;
    }

    public void run() {
        Money cost = inputCost();
        LottoGame lottoGame = buyLottos(cost);
        Lotto lotto = inputWinningLotto();
        WinningLotto winningLotto = inputBonusNumber(lotto);

        LottoResult lottoResult = lottoGame.match(winningLotto);
        printResult(cost, lottoResult);
    }

    private Money inputCost() {
        return RetryHandler.retry(() -> Money.from(inputView.inputMoney()));
    }

    private LottoGame buyLottos(Money cost) {
        LottoGame lottoGame = new LottoGame(cost, lottosGenerator);
        List<LottoDto> lottoDtos = LottoMapper.toResponse(lottoGame.allLotto());
        outputView.printOfBuyLotto(lottoDtos);
        return lottoGame;
    }

    private Lotto inputWinningLotto() {
        return RetryHandler.retry(() -> Lotto.of(inputView.inputWinningNumbers()));
    }

    private WinningLotto inputBonusNumber(Lotto lotto) {
        return RetryHandler.retry(() -> WinningLotto.of(lotto, inputView.inputBonusNumber()));
    }

    private void printResult(Money cost, LottoResult lottoResult) {
        outputView.printWinningResult(LottoMapper.toResponse(lottoResult));
        Money winningPrize = lottoResult.totalPrize();
        outputView.printProfit(cost.calculateProfitRate(winningPrize));
    }
}
