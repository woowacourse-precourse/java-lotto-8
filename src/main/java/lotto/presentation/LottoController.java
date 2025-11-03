package lotto.presentation;

import lotto.domain.Lotto;
import lotto.domain.WinningResult;
import lotto.service.LottoService;
import lotto.service.WinningService;
import lotto.io.InputReader;
import lotto.io.OutputWriter;
import lotto.util.LottoConstant;

import java.util.List;

public class LottoController {

    private final InputReader inputReader;
    private final OutputWriter outputWriter;
    private final LottoService lottoService;
    private final WinningService winningService;

    public LottoController() {
        this.inputReader = new InputReader();
        this.outputWriter = new OutputWriter();
        this.lottoService = new LottoService();
        this.winningService = new WinningService();
    }

    public void run() {
        List<Lotto> lottos = purchaseLottos();
        WinningResult result = checkWinning(lottos);
        printStatistics(result, lottos.size() * LottoConstant.LOTTO_PRICE);
    }

    private List<Lotto> purchaseLottos() {
        outputWriter.printMessage(LottoConstant.MESSAGE_ENTER_PURCHASE_AMOUNT);
        int purchaseAmount = getPurchaseAmount();
        int lottoCount = lottoService.calculateLottoCount(purchaseAmount);
        List<Lotto> lottos = lottoService.generateLottos(lottoCount);
        outputWriter.printLottos(lottos);
        return lottos;
    }

    private int getPurchaseAmount() {
        try {
            return inputReader.readPurchaseAmount();
        } catch (IllegalArgumentException e) {
            outputWriter.printMessage(e.getMessage());
            return getPurchaseAmount();
        }
    }

    private WinningResult checkWinning(List<Lotto> lottos) {
        List<Integer> winningNumbers = getWinningNumbers();
        Lotto winningLotto = lottoService.createWinningLotto(winningNumbers);
        int bonusNumber = getBonusNumber(winningNumbers);
        return winningService.calculateResults(lottos, winningLotto, bonusNumber);
    }

    private List<Integer> getWinningNumbers() {
        outputWriter.printMessage(LottoConstant.MESSAGE_ENTER_WINNING_NUMBERS);
        try {
            return inputReader.readWinningNumbers();
        } catch (IllegalArgumentException e) {
            outputWriter.printMessage(e.getMessage());
            return getWinningNumbers();
        }
    }

    private int getBonusNumber(List<Integer> winningNumbers) {
        outputWriter.printMessage(LottoConstant.MESSAGE_ENTER_BONUS_NUMBER);
        try {
            return inputReader.readBonusNumber(winningNumbers);
        } catch (IllegalArgumentException e) {
            outputWriter.printMessage(e.getMessage());
            return getBonusNumber(winningNumbers);
        }
    }

    private void printStatistics(WinningResult result, int purchaseAmount) {
        outputWriter.printStatistics(result);
        long totalPrize = result.calculateTotalPrize();
        double profitRate = winningService.calculateProfitRate(totalPrize, purchaseAmount);
        outputWriter.printProfitRate(profitRate);
    }
}
