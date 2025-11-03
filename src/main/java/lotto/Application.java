package lotto;

import lotto.domain.LottoGenerator;
import lotto.domain.Result;
import lotto.domain.WinningNumbers;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        int money = InputView.readMoney();
        int count = money / 1000;

        List<Lotto> tickets = LottoGenerator.generateMany(count);
        OutputView.printTickets(tickets);

        WinningNumbers winningNumbers = InputView.readWinningNumbers();

        Result result = new Result(tickets, winningNumbers, money);
        OutputView.printResult(result);
    }
}
