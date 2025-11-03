package lotto.controller;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lottos;
import lotto.domain.Money;
import lotto.domain.Result;
import lotto.domain.WinningNumbers;
import lotto.service.LottoService;
import lotto.view.InputParser;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService service;

    public LottoController(InputView inputView, OutputView outputView, LottoService service) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.service = service;
    }

    public void run() {
        try {
            Money money = readValidMoney();
            Lottos lottos = service.purchase(money);
            outputView.printPurchased(lottos);
            WinningNumbers winning = readValidWinningNumbers();
            Result result = service.evaluate(lottos, winning);
            outputView.printStatistics(result, money);
        } finally {
            Console.close();
        }
    }

    private Money readValidMoney() {
        while (true) {
            try {
                String input = inputView.readMoney();
                int amount = InputParser.parseMoney(input);
                return new Money(amount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningNumbers readValidWinningNumbers() {
        while (true) {
            try {
                String winningInput = inputView.readWinningNumbers();
                String bonusInput = inputView.readBonusNumber();
                return new WinningNumbers(
                        InputParser.parseWinningNumbers(winningInput),
                        InputParser.parseBonusNumber(bonusInput)
                );
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}