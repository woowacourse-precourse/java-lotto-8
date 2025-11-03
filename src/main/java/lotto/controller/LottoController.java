package lotto.controller;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import lotto.controller.dto.LottosPurchase;
import lotto.domain.BasicNumbers;
import lotto.domain.BonusNumber;
import lotto.domain.LottoMachine;
import lotto.domain.Lottos;
import lotto.domain.Money;
import lotto.domain.WinningNumbers;
import lotto.domain.WinningResult;
import lotto.view.ErrorView;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final LottoMachine lottoMachine;
    private final InputParser inputParser;
    private final InputView inputView;
    private final OutputView outputView;
    private final ErrorView errorView;

    public LottoController(LottoMachine lottoMachine, InputParser inputParser, InputView inputView,
                           OutputView outputView,
                           ErrorView errorView) {
        this.lottoMachine = lottoMachine;
        this.inputParser = inputParser;
        this.inputView = inputView;
        this.outputView = outputView;
        this.errorView = errorView;
    }

    public void run() {
        LottosPurchase lottosPurchase = getInput(this::getLottosPurchase);
        outputView.printBuyingHistory(lottosPurchase.lottos().getLottos());

        BasicNumbers basicNumbers = getInput(this::getBasicNumbers);
        WinningNumbers winningNumbers = getInput(this::getWinningNumbers, basicNumbers);

        WinningResult winningResult = lottosPurchase.lottos().determineRanks(winningNumbers);
        outputView.printWinningResult(winningResult);
        outputView.printRateOfReturn(winningResult.calculateRateOfReturn(lottosPurchase.money()));

        Console.close();
    }

    private <T> T getInput(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                errorView.printError(e.getMessage());
            }
        }
    }

    private <I, O> O getInput(Function<I, O> function, I param) {
        while (true) {
            try {
                return function.apply(param);
            } catch (IllegalArgumentException e) {
                errorView.printError(e.getMessage());
            }
        }
    }

    private LottosPurchase getLottosPurchase() {
        Money money = getMoney();
        Lottos lottos = lottoMachine.createLottos(money);
        return new LottosPurchase(money, lottos);
    }

    private Money getMoney() {
        String buyingPrice = inputView.getBuyingPrice();
        int money = inputParser.parsePrice(buyingPrice);
        return new Money(money);
    }

    private BasicNumbers getBasicNumbers() {
        String numbers = inputView.getBasicNumbers();
        List<Integer> basicNumbers = inputParser.parseBasicNumbers(numbers);
        return new BasicNumbers(basicNumbers);
    }

    private WinningNumbers getWinningNumbers(BasicNumbers basicNumbers) {
        String number = inputView.getBonusNumber();
        int basicNumber = inputParser.parseBonusNumber(number);
        return new WinningNumbers(basicNumbers, new BonusNumber(basicNumber));
    }
}
