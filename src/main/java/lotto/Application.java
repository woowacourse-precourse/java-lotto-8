package lotto;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoMachine lottoMachine = new LottoMachine();

        int amount = inputView.readPurchaseAmount();
        int count = amount / LottoMachine.PRICE;

        List<Lotto> tickets = lottoMachine.generateLottos(count);
        outputView.printPurchasedLottos(tickets);

        List<Integer> winningNumbers = inputView.readWinningNumbers();
        int bonusNumber = inputView.readBonusNumber();

        WinningNumbers winning = new WinningNumbers(winningNumbers, bonusNumber);
        outputView.printResult(tickets, winning, amount);
    }
}
