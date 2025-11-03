package lotto.controller;

import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoPurchaseAmount;
import lotto.domain.WinningLotto;
import lotto.dto.LottoDto;
import lotto.dto.LottoStatusDto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;

    public LottoController(InputView inputView, OutputView outputView, LottoService lottoService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoService = lottoService;
    }

    public void run() {
        LottoPurchaseAmount purchaseAmount = askForPurchaseAmount();
        List<Lotto> purchasedLottos = purchaseLottos(purchaseAmount);

        WinningLotto winningLotto = askForWinningLotto();

        LottoStatusDto resultStatus = lottoService.createResult(purchasedLottos, winningLotto, purchaseAmount);
        outputView.printStatistics(resultStatus);
    }

    private LottoPurchaseAmount askForPurchaseAmount() {
        while (true) {
            try {
                String input = inputView.askForMoney();
                return LottoPurchaseAmount.from(input);
            } catch (IllegalArgumentException e) {
                inputView.printError(e.getMessage());
            }
        }
    }

    private List<Lotto> purchaseLottos(LottoPurchaseAmount purchaseAmount) {
        List<Lotto> lottos = lottoService.issueLottos(purchaseAmount);

        outputView.printPurchasedLottoCount(lottos.size());
        List<LottoDto> lottoDtos = lottos.stream()
                .map(LottoDto::from)
                .toList();
        outputView.printLottoIssued(lottoDtos);

        return lottos;
    }

    private WinningLotto askForWinningLotto() {
        Lotto winningNumbers = askForWinningNumbers();
        BonusNumber bonusNumber = askForBonusNumber(winningNumbers);
        return new WinningLotto(winningNumbers, bonusNumber);
    }

    private Lotto askForWinningNumbers() {
        while (true) {
            try {
                String input = inputView.askForLottoNumbers();
                return Lotto.from(input);
            } catch (IllegalArgumentException e) {
                inputView.printError(e.getMessage());
            }
        }
    }

    private BonusNumber askForBonusNumber(Lotto winningNumbers) {
        while (true) {
            try {
                String input = inputView.askForBonusNumbers();
                BonusNumber bonusNumber = BonusNumber.from(input);
                validateBonusNumberDuplication(winningNumbers, bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                inputView.printError(e.getMessage());
            }
        }
    }

    private void validateBonusNumberDuplication(Lotto winningNumbers, BonusNumber bonusNumber) {
        new WinningLotto(winningNumbers, bonusNumber);
    }
}