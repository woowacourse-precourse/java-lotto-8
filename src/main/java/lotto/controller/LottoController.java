package lotto.controller;

import java.util.List;
import lotto.config.LottoConfig;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.LottoStore;
import lotto.domain.Lottos;
import lotto.domain.WinningLotto;
import lotto.service.InputParser;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final InputParser inputParser;
    private final LottoStore lottoStore;

    public LottoController(InputView inputView, OutputView outputView, InputParser inputParser, LottoStore lottoStore) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.inputParser = inputParser;
        this.lottoStore = lottoStore;
    }

    public void run() {
        try {
            Lottos purchasedLottos = purchaseLottos();
            outputView.printPurchasedLottos(purchasedLottos);

            WinningLotto winningLotto = createWinningLotto();

            showGameResult(purchasedLottos, winningLotto);
        } catch (IllegalArgumentException e) {
            outputView.printError(e.getMessage());
        }
    }

    private Lottos purchaseLottos() {
        String inputAmount = inputView.readPurchaseAmount();
        int purchaseAmount = inputParser.parsePurchaseAmount(inputAmount);
        return lottoStore.purchaseLotto(purchaseAmount);
    }

    private WinningLotto createWinningLotto() {
        Lotto winningNumbers = readWinningNumbers();
        return readBonusNumber(winningNumbers);
    }

    private Lotto readWinningNumbers() {
        String inputNumbers = inputView.readWinningNumbers();
        List<Integer> numbers = inputParser.parseWinningNumbers(inputNumbers);
        return new Lotto(numbers);
    }

    private WinningLotto readBonusNumber(Lotto winningNumbers) {
        String inputBonus = inputView.readBonusNumber();
        int bonusNumber = inputParser.parseBonusNumber(inputBonus);
        return new WinningLotto(winningNumbers, bonusNumber);
    }

    private void showGameResult(Lottos purchasedLottos, WinningLotto winningLotto) {
        LottoResult lottoResult = purchasedLottos.calculateStatistics(winningLotto);
        long purchaseAmount = (long) purchasedLottos.getCount() * LottoConfig.LOTTO_PRICE.getValue();
        double profitRate = lottoResult.calculateProfitRate(purchaseAmount);

        outputView.printStatistics(lottoResult);
        outputView.printProfitRate(profitRate);
    }
}

