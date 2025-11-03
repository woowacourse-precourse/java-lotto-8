package lotto.model;

import java.util.ArrayList;
import java.util.List;

public class LottoStatistics {
    public static final int INIT_VALUE = 0;

    public List<StatisticsDto> calculateStatistics(Lotto winningLotto, List<Lotto> lottoRepository, int bonusNumber) {
        List<StatisticsDto> statistics = initStatistics();

        for (Lotto lotto : lottoRepository) {
            MatchCount result = determineResult(winningLotto, lotto, bonusNumber);
            if (result != MatchCount.NONE) {
                updateStatistics(statistics, result);
            }
        }
        return statistics;
    }

    public int calculateTotalPrize(List<StatisticsDto> statistics) {
        int totalPrize = 0;
        for (StatisticsDto dto : statistics) {
            totalPrize += dto.matchCount().getPrize() * dto.amount();
        }
        return totalPrize;
    }

    public double calculateProfitRate(int totalPrize, int totalPurchaseAmount) {
        if (totalPurchaseAmount == 0) {
            return 0.0;
        }
        return Math.round((double) totalPrize / totalPurchaseAmount * 10000) / 100.0;
    }

    private List<StatisticsDto> initStatistics() {
        List<StatisticsDto> list = new ArrayList<>();
        for (MatchCount matchCount : MatchCount.values()) {
            list.add(new StatisticsDto(matchCount, INIT_VALUE));
        }
        return list;
    }

    private MatchCount determineResult(Lotto winningLotto, Lotto lotto, int bonusNumber) {
        int matchCount = countMatches(lotto.getNumbers(), winningLotto.getNumbers());
        boolean bonusMatched = lotto.getNumbers().contains(bonusNumber);
        return findMatchCount(matchCount, bonusMatched);
    }

    private void updateStatistics(List<StatisticsDto> statistics, MatchCount result) {
        for (int i = 0; i < statistics.size(); i++) {
            StatisticsDto dto = statistics.get(i);
            if (dto.matchCount() == result) {
                statistics.set(i, new StatisticsDto(dto.matchCount(), dto.amount() + 1));
                break;
            }
        }
    }

    private int countMatches(List<Integer> lottoNumbers, List<Integer> winningNumbers) {
        int count = 0;
        for (int number : lottoNumbers) {
            if (winningNumbers.contains(number)) {
                count++;
            }
        }
        return count;
    }

    private MatchCount findMatchCount(int matchCount, boolean bonusMatched) {
        for (MatchCount value : MatchCount.values()) {
            if (value.getMatchCount() == matchCount && value.isBonusMatch() == bonusMatched) {
                return value;
            }
        }
        return MatchCount.NONE;
    }
}
