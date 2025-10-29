package lotto.service;

import lotto.common.util.ProfitCalculator;
import lotto.common.util.RandomNumbersGenerator;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.Result;
import lotto.domain.WinningNumbers;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoService {

    private final RandomNumbersGenerator randomNumbersGenerator;

    public LottoService(RandomNumbersGenerator randomNumbersGenerator) {
        this.randomNumbersGenerator = randomNumbersGenerator;
    }

    public List<Lotto> buy(int purchaseAmount) {
        int count = purchaseAmount / 1000;
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(new Lotto(randomNumbersGenerator.pick()));
        }

        return lottos;
    }

    public Result evaluate(List<Lotto> lottos, WinningNumbers winningNumbers) {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        int totalPrize = 0;

        List<Integer> winNums = winningNumbers.getLottoNumbers();
        int bonus = winningNumbers.getBonusNumber();

        for (Lotto lotto : lottos) {
            List<Integer> nums = lotto.getNumbers();

            int match = (int) nums.stream().filter(winNums::contains).count();
            boolean bonusMatched = nums.contains(bonus);

            Rank rank = Rank.of(match, bonusMatched);
            counts.merge(rank, 1, Integer::sum);
            totalPrize += rank.prize();
        }

        return new Result(counts, totalPrize);
    }

    public String profitPercent(Result result, int purchaseAmount) {
        return ProfitCalculator.calculate(result.totalPrize(), purchaseAmount);
    }
}
