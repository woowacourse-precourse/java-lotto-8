package lotto;

import java.util.List;
import java.util.Map;

public class Application {
    public static void main(String[] args) {
        String moneyAmount = InputUtil.readAmount();
        List<Integer> winningNumber = InputUtil.readWinningNumber();
        int bonusNumber = InputUtil.readBonusNumber();

        List<Lotto> boughtLottos = LottoSellingMachine.sell(moneyAmount);
        OutputUtil.boughtLottoAmount(boughtLottos);

        Map<MatchingCount, Integer> matchingSituation =
                LottoWinningRateUtil.getMatchingSituation(winningNumber, boughtLottos, bonusNumber);
        double returnRate = LottoWinningRateUtil.getReturnRate(matchingSituation, Integer.parseInt(moneyAmount));
        OutputUtil.matchingSituation(matchingSituation);
        OutputUtil.returnRate(returnRate);
    }
}
