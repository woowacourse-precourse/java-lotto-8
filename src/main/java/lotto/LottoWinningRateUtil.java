package lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoWinningRateUtil {

    public static Map<MatchingCount, Integer> getMatchingSituation(List<Integer> winningNumber, List<Lotto> boughtLottos, int bonusNumber) {
        Map<MatchingCount, Integer> matchingSituation = new EnumMap<>(MatchingCount.class);
        initializeValue(matchingSituation);
        compareNumbers(winningNumber, boughtLottos, bonusNumber, matchingSituation);
        return matchingSituation;
    }

    public static double getReturnRate(Map<MatchingCount, Integer> matchingSituation, int moneyAmount) {
        double total = 0.0;
        for (MatchingCount matchingCount : matchingSituation.keySet()) {
            total += matchingCount.getWinningMoney() * matchingSituation.get(matchingCount);
        }
        double rate = total / moneyAmount * 1000;
        return Math.round(rate) / 10.0;
    }

    private static void compareNumbers(List<Integer> winningNumber, List<Lotto> boughtLottos, int bonusNumber, Map<MatchingCount, Integer> matchingSituation) {
        for (Lotto boughtLotto : boughtLottos) {
            MatchingCount matchingSituationKey = boughtLotto.getMatchingCount(winningNumber, bonusNumber);
            matchingSituation.put(matchingSituationKey, matchingSituation.get(matchingSituationKey) + 1);
        }
    }

    private static void initializeValue(Map<MatchingCount, Integer> matchingSituation) {
        for (MatchingCount mc : MatchingCount.values()) {
            matchingSituation.put(mc, 0);
        }
    }
}
