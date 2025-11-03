package lotto.Controller;

import lotto.Model.*;
import lotto.Model.Service.LottoChecker;
import lotto.Model.Result.LottoResult;
import lotto.Model.Service.LottoIssuanceService;
import lotto.Model.Service.NumbersReader;
import lotto.View.InputView;
import lotto.View.OutputView;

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
