package lotto;

import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.Money;
import lotto.domain.Parser;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final Parser parser;

    public LottoController(InputView inputView, OutputView outputView, Parser parser) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.parser = parser;
    }

    public void run() {
        Money money = inputMoney();
        Lottos lottos = Lottos.buy(money);
        outputView.printBuyLottoMessage(lottos);

        Lotto winningNumbers = inputWinningNumber();
        LottoNumber bonusNumber = inputBonusNumber(winningNumbers);

        LottoResult lottoResult = LottoResult.evaluate(lottos, winningNumbers, bonusNumber);
        double profitRate = lottoResult.profitRate(money);

        outputView.printResult(lottoResult, profitRate);
    }

    private Money inputMoney() {
        while(true) {
            try {
                outputView.printInputMoneyMessage();
                return Money.from(inputView.userInput());
            } catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }

    private Lotto inputWinningNumber() {
        while(true) {
            try {
                outputView.printInputWinningNumberMessage();
                return parser.parseNumber(inputView.userInput());
            } catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }

    private LottoNumber inputBonusNumber(Lotto winningNumbers) {
        while(true) {
            try {
                outputView.printInputBonusNumberMessage();
                LottoNumber bonusNumber = LottoNumber.from(inputView.userInput());
                winningNumbers.checkDuplicateBonusNumber(bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }
}
