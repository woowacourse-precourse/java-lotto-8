package lotto.Controller;

import lotto.View.InputView;
import lotto.View.OutputView;
import lotto.Validate.PurchaseAmount;
import lotto.Validate.WinningNumbers;
import lotto.Validate.BonusNumber;
import lotto.Service.Caculate;
import lotto.Lotto;
import java.util.List;
import java.util.ArrayList;
import camp.nextstep.edu.missionutils.Randoms;

public class LottoController {
    public static void run() {
        try {
            int purchaseAmount = readPurchaseAmount();
            List<Lotto> lottoList = issueLottos(purchaseAmount);
            List<Integer> winningNumbers = readWinningNumbers();
            int bonusNumber = readBonusNumber();
            printStatistics(lottoList, winningNumbers, bonusNumber, purchaseAmount);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
    
    private static int readPurchaseAmount() {
        return PurchaseAmount.validate(InputView.readPurchaseAmount());
    }

    private static List<Lotto> issueLottos(int purchaseAmount) {
        OutputView.printPurchaseLottoAmount(purchaseAmount);
        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < purchaseAmount; i++) {
            Lotto lotto = new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6));
            OutputView.printLottoNumbers(lotto.getNumbers());
            lottoList.add(lotto);
        }
        return lottoList;
    }

    private static List<Integer> readWinningNumbers() {
        return WinningNumbers.validate(InputView.readWinningNumbers());
    }

    private static int readBonusNumber() {
        return BonusNumber.validate(InputView.readBonusNumber());
    }

    private static void printStatistics(List<Lotto> lottoList, List<Integer> winningNumbers, int bonusNumber, int purchaseAmount) {
        int[] winningStatistics = Caculate.winningStatistics(lottoList, winningNumbers, bonusNumber);
        float profitRate = Caculate.ProfitRate(purchaseAmount, winningStatistics);
        OutputView.printWinningStatistics(winningStatistics, profitRate);
    }
}
