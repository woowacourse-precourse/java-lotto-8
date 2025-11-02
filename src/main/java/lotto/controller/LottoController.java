package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.dto.LottoResult;
import lotto.service.issuer.LottoIssuer;
import lotto.service.resultcalculator.LottoResultCalculator;
import lotto.ui.input.InputHandler;
import lotto.ui.output.OutputHandler;

public class LottoController {

    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;
    private final LottoIssuer issuer;
    private final LottoResultCalculator resultCalculator;

    public LottoController(InputHandler inputHandler, OutputHandler outputHandler, LottoIssuer issuer,
                           LottoResultCalculator resultCalculator) {
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
        this.issuer = issuer;
        this.resultCalculator = resultCalculator;
    }

    public LottoResult runLotto() {
        List<Lotto> issuedLottos = issueLottos();

        return calculateLottoResult(issuedLottos);
    }

    private LottoResult calculateLottoResult(List<Lotto> issuedLottos) {
        List<Integer> winningNumber = inputHandler.inputWinningNumber();
        int bonusNumber = inputHandler.inputBonusNumber(winningNumber);

        LottoResult lottoResult = resultCalculator.calculate(issuedLottos, winningNumber, bonusNumber);
        outputHandler.printLottoResult(lottoResult);
        return lottoResult;
    }

    private List<Lotto> issueLottos() {
        Integer purchaseMoney = inputHandler.inputMoney();
        List<Lotto> issuedLottos = issuer.issue(purchaseMoney);
        outputHandler.printLottos(issuedLottos);
        return issuedLottos;
    }
}
