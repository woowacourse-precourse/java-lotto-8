package lotto.domain;

import java.security.PublicKey;
import java.util.*;

import static lotto.exception.ErrorMassage.NULL_POINTER_EXCEPTION_MASSAGE;

public class Result {
    private final Map<Rank, Integer> rankResult;

    public Result(Map<Rank, Integer> rankResult) {
        validate(rankResult);
        this.rankResult = new EnumMap<>(rankResult);
        setInitRank();
    }

    private void setInitRank(){
        for(Rank rank:Rank.values()){
            rankResult.put(rank, rankResult.getOrDefault(rank, 0));
        }
    }

    private void validate(Map<Rank, Integer> rankResult){
        if(rankResult == null){
            throw new NullPointerException(NULL_POINTER_EXCEPTION_MASSAGE.getMessage());
        }
    }

    public int getCount(Rank rank){
        return rankResult.get(rank);
    }

    public float calculateProfitPercent(Money money){
        long profit = sumProfit();
        int startMoney = money.getStartMoney();
        return (float) profit / startMoney * 100;
    }

    private long sumProfit() {
        long profit = 0L;
        Set<Rank> ranks = rankResult.keySet();
        for(Rank rank : ranks){
            profit += (rank.getPrize() * rankResult.get(rank));
        }
        return profit;
    }

    public String getMatchResultPrintFormat() {
        StringBuilder result = new StringBuilder();
        List<Rank> ranks = Rank.sortRank();
        ranks.forEach(rank -> {
            result.append(rank.getPresentPrize()).append(" - ").append(rankResult.get(rank)).append("개");
            result.append("\n");
        });
        return result.toString();
    }
}

