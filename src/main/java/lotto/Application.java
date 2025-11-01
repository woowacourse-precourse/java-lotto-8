package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.view.Input;
import lotto.view.LottoPrinter;

public class Application {
    private static final int COUNT_OF_WINNING_NUMBERS = 6;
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
        List<Integer> winningNumbers = new ArrayList<>();
        String[] input = Console.readLine().split(",");
        for (int i = 0; i < COUNT_OF_WINNING_NUMBERS; i++) {
            winningNumbers.add(Integer.parseInt(input[i]));
        }

        int bonusNumber = Integer.parseInt(Console.readLine());
        winningNumbers.add(bonusNumber);

//        HashMap<Integer, Integer> result = LottoMatcher.match(lottos, winningNumbers);
    }
}
