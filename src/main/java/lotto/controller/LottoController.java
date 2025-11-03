package lotto.controller;

import lotto.model.*;
import lotto.model.service.LottoChecker;
import lotto.model.result.LottoResult;
import lotto.model.service.LottoIssuanceService;
import lotto.model.service.NumbersReader;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView = new OutputView();
    private final LottoResult lottoResult = new LottoResult();

    public LottoController(InputView inputView){
        this.inputView = inputView;
    }

    public void startLotto(){

        inputView.inputLottoPrice();
        int lottoCount = inputView.getLottoCount();

        Lottos lottos = LottoIssuanceService.issueLotto(lottoCount);
        outputView.printLottoCount(lottos);

        WinningNumber winningNumber = NumbersReader.readWinningNumbers(inputView);
        BonusNumber bonusNumber = NumbersReader.readBonusNumber(inputView, winningNumber);

        LottoChecker.compareBetweenLottoNumbersAndWinningNumbers(lottos, winningNumber, bonusNumber, lottoResult);

        outputView.printResult(lottoResult, inputView.getLottoPrice());

    }

}
