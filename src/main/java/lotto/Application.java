package lotto;

import java.util.HashMap;
import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoMatcher;
import lotto.domain.WinningLotto;
import lotto.domain.WinningNumber;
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
        WinningNumber winningNumber = new WinningNumber(Input.readWinningNumbers());

        LottoPrinter.printBonusNumberPrompt();
        BonusNumber bonusNumber = new BonusNumber(Input.readBonusNumber());

        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);

        HashMap<Integer, Integer> matchResult = LottoMatcher.match(lottos, winningLotto);
        for (Integer matchCount : matchResult.keySet()) {
            System.out.println(matchCount + "개 일치: " + matchResult.get(matchCount) + "개");
        }
    }
}
