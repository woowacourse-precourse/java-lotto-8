package lotto.controller;

import lotto.domain.amount.BuyAmount;
import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoBonusNumber;
import lotto.domain.result.LottoWinnerNumber;
import lotto.domain.result.LottoWinnerResult;
import lotto.template.InputRetryTemplate;
import lotto.util.InputParser;
import lotto.util.LottoGameGenerator;
import lotto.validate.Input.InputValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final InputValidator inputValidator;

    public LottoController(InputView inputView, OutputView outputView, InputValidator inputValidator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.inputValidator = inputValidator;
    }

    public void run() {

        BuyAmount buyAmount = readBuyAmount();
        List<Lotto> buyLottos = LottoGameGenerator.getLottoGameList(buyAmount);
        outputView.printLottosNumber(buyLottos);

        LottoWinnerNumber lottoWinnerNumber = readLottoWinnerNumber();

        LottoWinnerResult winnerResult = new LottoWinnerResult(lottoWinnerNumber, buyLottos);
        outputView.printWinnerResult(winnerResult);
    }

    private BuyAmount readBuyAmount() {
        return InputRetryTemplate.retryInput(() -> {

            String buyAmount = inputView.read(InputView.READ_BUY_AMOUNT_MESSAGE);
            inputValidator.buyAmountValidate(buyAmount);

            return new BuyAmount(InputParser.parseNumber(buyAmount));
        });
    }

    private LottoWinnerNumber readLottoWinnerNumber() {

        Lotto winnerNumber = readLottoNumber();

        return InputRetryTemplate.retryInput(() -> {
            LottoBonusNumber bonusNumber = readBonusNumber();

            return new LottoWinnerNumber(winnerNumber, bonusNumber);
        });
    }

    private Lotto readLottoNumber() {
        return InputRetryTemplate.retryInput(() -> {

            String winnerNumber = inputView.read(InputView.READ_WINER_LOTTO_NUMBER_MESSAGE);
            inputValidator.winnerNumberValidate(winnerNumber);

            return new Lotto(InputParser.winnerNumberParse(winnerNumber));
        });
    }

    private LottoBonusNumber readBonusNumber() {
        return InputRetryTemplate.retryInput(() -> {

            String bonusNumber = inputView.read(InputView.READ_BONUS_LOTTO_NUMBER_MESSAGE);
            inputValidator.bonusNumberValidate(bonusNumber);

            return new LottoBonusNumber(InputParser.parseNumber(bonusNumber));
        });
    }
}
