package lotto;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoRepository {

    private List<Lotto> lottoList = new ArrayList<>();
    private Map<Rank, Integer> results = new EnumMap<>(Rank.class);

    public LottoRepository() {
        for(Rank r : Rank.values()) {
            results.put(r, 0);
        }
    }

    public void addLottoList(Lotto lotto) {
        lottoList.add(lotto);
    }

    public List<Lotto> getLottoList() {
        return lottoList;
    }

    public void addResult(Rank rank) {
        results.put(rank, results.get(rank) + 1);
    }

    public int count(Rank rank) {
        return results.get(rank);
    }

    public long totalIncome() {
        long sum = 0;
        for (Rank r : Rank.values()) {
            sum += (long) r.getPrize() * results.get(r);
        }
        return sum;
    }
}
