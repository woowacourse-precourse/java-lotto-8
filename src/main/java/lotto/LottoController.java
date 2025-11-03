package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoController {

    public List<Lotto> newLotto(int amount) {
        List<Lotto> lottos = new ArrayList<Lotto>();
        for (int i = 0; i < amount; i++) {
            lottos.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }
        return lottos;
    }

    public int moneyToLottoAmount(int money) {
        if (money <= 0 || !isInThousands(money)) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위의 양수여야 합니다.");
        }
        return money / 1000;
    }

    private boolean isInThousands(int money) {
        return (money % 1000 == 0);
    }

    public Lotto winningLotto(List<Integer> numbers) {
        return new Lotto(numbers);
    }

    public int bonusNumber(int bonus) {
        return bonus;
    }

    public List<Integer> statisticsOnWinnings(List<Lotto> lottos, Lotto winningLotto, int bonus) {
        Map<Rank, Integer> statistics = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            statistics.put(rank, 0);
        }

        populateStatistics(lottos, winningLotto, bonus, statistics);
        
        List<Integer> result = new ArrayList<>();
        result.add(statistics.get(Rank.THREE_MATCH));
        result.add(statistics.get(Rank.FOUR_MATCH));
        result.add(statistics.get(Rank.FIVE_MATCH));
        result.add(statistics.get(Rank.FIVE_MATCH_BONUS));
        result.add(statistics.get(Rank.SIX_MATCH));
        return result;
    }

    private void populateStatistics(List<Lotto> lottos, Lotto winningLotto, int bonus, Map<Rank, Integer> statistics) {
        for (Lotto lotto : lottos) {
            long matchCount = lotto.getNumbers().stream()
                    .filter(winningLotto.getNumbers()::contains)
                    .count();
            boolean bonusMatch = lotto.getNumbers().contains(bonus);

            Rank rank = Rank.valueOf((int) matchCount, bonusMatch);
            statistics.put(rank, statistics.get(rank) + 1);
        }
    }

    public double calculateRateOfReturn(int money, List<Integer> staticsResult) {
        long totalPrize = 0;
        totalPrize += (long) staticsResult.get(0) * Rank.THREE_MATCH.getPrizeMoney()
                + (long) staticsResult.get(1) * Rank.FOUR_MATCH.getPrizeMoney()
                + (long) staticsResult.get(2) * Rank.FIVE_MATCH.getPrizeMoney()
                + (long) staticsResult.get(3) * Rank.FIVE_MATCH_BONUS.getPrizeMoney()
                + (long) staticsResult.get(4) * Rank.SIX_MATCH.getPrizeMoney();

        return  (double) totalPrize / money *100;
    }
}
