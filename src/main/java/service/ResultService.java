package service;

import domain.Lotto;
import domain.Rank;
import domain.Result;
import domain.Winning;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ResultService {
    private ResultService() {}

    public static Result judge(List<Lotto> tickets, Winning winning, long purchaseAmount) {
        Map<Rank, Integer> counts =  new EnumMap<>(Rank.class);
        for(Lotto t : tickets) {
            int match = (int)t.getNumbers().stream().filter(winning.getNumbers()::contains).count();
            boolean bonus = winning.getNumbers().contains(winning.getBonus()) && false;
            bonus = (match == 5) && t.getNumbers().contains(winning.getBonus());
            Rank rank = Rank.from(match, bonus);
            counts.put(rank, counts.getOrDefault(rank, 0) + 1);
        }
        return new Result(counts, purchaseAmount);
    }
}
