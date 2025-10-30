package lotto.service;

import lotto.Lotto;
import lotto.lottogenerator.LottoNumbersGenerator;

import java.util.*;

public class LottoService {

    private final LottoNumbersGenerator lottoNumbersGenerator;

    public LottoService(LottoNumbersGenerator lottoNumbersGenerator) {
        this.lottoNumbersGenerator = lottoNumbersGenerator;
    }

    public List<Lotto> initializeLottos(int purchaseCount) {
        final List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < purchaseCount; i++) {
            List<Integer> lottoNumbers = lottoNumbersGenerator.generateLottoNumbers();
            Lotto lotto = new Lotto(lottoNumbers);
            lottos.add(lotto);
        }
        return lottos;
    }

    public Map<LottoReward, Integer> getLottoRewardCount(
            List<Lotto> lottos, Set<Integer> myLottoNumbers, int bonusNumber
    ) {
        Map<LottoReward, Integer> rewardCount = new EnumMap<>(LottoReward.class);
        for (LottoReward lottoReward : LottoReward.values())
            rewardCount.put(lottoReward, 0);
        for (Lotto lotto : lottos) {
            boolean isBonusReward = false;
            int currentNumberCorrectCount = getSingleLottoCorrectCount(myLottoNumbers, lotto);
            if (currentNumberCorrectCount == LottoReward.FIVE.getCorrectCount() &&
                    lotto.getNumbers().contains(bonusNumber))
                isBonusReward = true;
            LottoReward lottoProfit = LottoReward.findByCount(currentNumberCorrectCount, isBonusReward);
            if (lottoProfit != null)
                rewardCount.put(lottoProfit, rewardCount.get(lottoProfit) + 1);
        }
        return rewardCount;
    }

    public int calculateTotalProfit(Map<LottoReward, Integer> rewardCount) {
        int sum = 0;
        for (Map.Entry<LottoReward, Integer> lottoRewardEntry : rewardCount.entrySet()) {
            sum += lottoRewardEntry.getKey().getProfit() * lottoRewardEntry.getValue();
        }
        return sum;
    }

    public double calculateProfitRate(int paymentAmount, int totalProfit) {
        return (double) totalProfit / paymentAmount * 100;
    }

    private static int getSingleLottoCorrectCount(Set<Integer> myLottoNumbers, Lotto lotto) {
        int correctCount = 0;
        for (int singleLottoNumber : lotto.getNumbers()) {
            if (myLottoNumbers.contains(singleLottoNumber)) {
                correctCount++;
            }
        }
        return correctCount;
    }

}
