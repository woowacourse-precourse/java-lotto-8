package lotto.service;

import static lotto.constant.LottoConstants.PRICE_UNIT;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.LottoNumberGenerator;
import lotto.model.LottoPrize;

public class LottoService {
    private static final double PERCENTAGE_MULTIPLIER = 100.0;
    private static final double ROUNDING_FACTOR = 10.0;

    public List<Lotto> generateLottos(int price) {
        int lottoCount = price / PRICE_UNIT;
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < lottoCount; i++) {
            Lotto lotto = new Lotto(LottoNumberGenerator.generate());
            lottos.add(lotto);
        }

        return lottos;
    }

    public Map<LottoPrize, Integer> getLottoResult(List<Lotto> lottos, List<Integer> winningNumbers, int bonusNumber) {
        Map<LottoPrize, Integer> result = new EnumMap<>(LottoPrize.class);
        for (LottoPrize prize : LottoPrize.values()) {
            result.put(prize, 0);
        }

        for (Lotto lotto : lottos) {
            int matchCount = lotto.countMatchingNumbers(winningNumbers);
            boolean matchBonus = lotto.containsNumber(bonusNumber);
            LottoPrize prize = LottoPrize.valueOf(matchCount, matchBonus);

            int previousCount = result.getOrDefault(prize, 0);
            result.put(prize, previousCount + 1);
        }

        return result;
    }

    public double computeReturnRate(Map<LottoPrize, Integer> lottoResult, int purchasePrice) {
        long total = 0L;
        for (LottoPrize lottoPrize : LottoPrize.values()) {
            int count = lottoResult.getOrDefault(lottoPrize, 0);
            total += (long) lottoPrize.getPrizeMoney() * count;
        }

        double returnRate = (double) total / purchasePrice * PERCENTAGE_MULTIPLIER;
        return (double) Math.round(returnRate * ROUNDING_FACTOR) / ROUNDING_FACTOR;
    }
}
