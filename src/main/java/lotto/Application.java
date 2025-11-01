package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.view.Input;
import lotto.view.LottoPrinter;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        LottoPrinter.printPurchaseAmountPrompt();
        int purchaseAmount = Input.readPurchaseAmount();
        System.out.println();

        LottoMachine lottoMachine = new LottoMachine();
        List<Lotto> lottos = lottoMachine.buy(purchaseAmount);
        LottoPrinter.printPurchasedLottos(lottos);
        System.out.println();

        LottoPrinter.printWinningNumberPrompt();
        List<Integer> winningNumbers = Input.readWinningNumbers();

        LottoPrinter.printBonusNumberPrompt();
        int bonusNumber = Integer.parseInt(Console.readLine());
        winningNumbers.add(bonusNumber);

//        HashMap<Integer, Integer> result = LottoMatcher.match(lottos, winningNumbers);
    }
}
