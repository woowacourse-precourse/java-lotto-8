package lotto.controller;

import java.util.List;
import java.util.Map;
import lotto.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public final class LottoController {
    private final InputView input;
    private final OutputView output;
    private final LottoService service;

    public LottoController(InputView input, OutputView output, LottoService service) {
        this.input = input;
        this.output = output;
        this.service = service;
    }

    public void run() {
        int money = readMoneySafely();
        List<Lotto> tickets = service.issue(money);
        output.printPurchased(tickets);
        WinningNumbers winning = readWinningSafely();
        Map<Rank, Integer> stats = service.evaluate(tickets, winning);
        double ratio = service.yield(stats, money);
        output.printStats(stats, ratio);
    }

    private int readMoneySafely() {
        while (true) {
            try {
                return input.readMoney();
            } catch (IllegalArgumentException e) {
                output.printError(e.getMessage());
            }
        }
    }

    private WinningNumbers readWinningSafely() {
        while (true) {
            try {
                List<Integer> numbers = input.readWinningNumbers();
                int bonus = input.readBonusNumber(numbers);
                return new WinningNumbers(numbers, bonus);
            } catch (IllegalArgumentException e) {
                output.printError(e.getMessage());
            }
        }
    }
}


