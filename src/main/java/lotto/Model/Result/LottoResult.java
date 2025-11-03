package lotto.Model.Result;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {

    private static final int DEFAULT_VALUE = 0;
    private static final int PERCENT = 100;

    private final Map<Rank, Integer> counts = new EnumMap<>(Rank.class);

    public LottoResult(){
        for (Rank r : Rank.values()){
            counts.put(r, DEFAULT_VALUE);
        }
    }

    public void add(Rank rank){
        counts.put(rank, counts.get(rank) + 1);
    }

    private long totalPrize(){
        long sum = 0L;
        for (Rank r : Rank.values()){
            sum += (long) counts.get(r) * r.getPrize();
        }
        return sum;
    }

    public int getCount(Rank rank){
        return counts.get(rank);
    }

    public double getProfitRate(long purchasePrice){
        return (double) totalPrize() / purchasePrice * PERCENT;
    }
}
