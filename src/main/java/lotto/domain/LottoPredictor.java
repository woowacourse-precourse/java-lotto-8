package lotto.domain;

import java.util.List;
import lotto.Lotto;
import lotto.domain.strategy.NumberGenerateStrategy;

public class LottoPredictor {

    private NumberGenerateStrategy defaultStrategy;
    private WinningNumbers winningNumbers;

    private WinningNumbers initializeWinningNumbers(NumberGenerateStrategy strategy) {
        List<Integer> numbers = strategy.generateNumbers();
        Integer bonusNumber = strategy.generateNumber();
        if (numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
        return new WinningNumbers(numbers, bonusNumber);
    }

    public Result predict(Lottos lottos, NumberGenerateStrategy customStrategy) {
        winningNumbers = initializeWinningNumbers(customStrategy);
        return predict(lottos);
    }

    public Result predict(Lottos lottos) {
        Result result = new Result();
        for (Lotto lotto : lottos.getLottos()) {
            matchAndUpdateResult(lotto, result);
        }
        return result;
    }

    private void matchAndUpdateResult(Lotto lotto, Result result) {
        int matchCount = lotto.matchCount(winningNumbers.getNumbers());
        boolean hasBonus = lotto.contains(winningNumbers.getBonusNumber());
        Rank rank = Rank.findRank(matchCount, hasBonus);
        result.addCount(rank);
    }
}
