package lotto.domain.result;

import lotto.domain.LottoWinnerNumber;
import lotto.domain.lotto.Lotto;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import static lotto.domain.result.LottoRank.*;

public class LottoWinnerResult {

    private final Map<LottoRank, RankCount> result;
    private final double  averageReturn;

    public LottoWinnerResult(LottoWinnerNumber lottoWinnerNumber, List<Lotto> lottos) {
        this.result = resultCalculate(lottoWinnerNumber, lottos);
        this.averageReturn = getAverage();
    }

    private Map<LottoRank, RankCount> resultCalculate(LottoWinnerNumber lottoWinnerNumber, List<Lotto> lottos) {
        HashMap<LottoRank, RankCount> rankMap = getRankMap();

        lottos.stream()
                .forEach((lotto -> {
                    rankMap.get(lottoWinnerNumber.getLottoMatchRank(lotto)).add();
                }));

        return rankMap;
    }

    private double getAverage(){
        return (getSum() / (getLottoCount() * 1000)) * 100;
    }

    private double getSum(){
        return result.entrySet().stream()
                .mapToDouble((entry) -> {
                    int prizeMoney = entry.getKey().getPrizeMoney();
                    int count = entry.getValue().getCount();
                    return prizeMoney * count;
                }).sum();
    }

    private double getLottoCount(){
        double sum = result.values().stream()
                .mapToDouble(RankCount::getCount)
                .sum();
        return sum;
    }

    private HashMap<LottoRank, RankCount> getRankMap() {
        HashMap<LottoRank, RankCount> rank = new LinkedHashMap<>();
        rank.put(NONE, new RankCount());
        rank.put(FIFTH, new RankCount());
        rank.put(FOURTH, new RankCount());
        rank.put(THIRD, new RankCount());
        rank.put(SECOND, new RankCount());
        rank.put(FIRST, new RankCount());
        return rank;
    }

    public Map<LottoRank, RankCount> getResult() {
        return result;
    }

    public double getAverageReturn() {
        return averageReturn;
    }
}
