package lotto.domain;

import java.util.EnumMap;
import java.util.List;

public class LottoStatistics {
    private final EnumMap<WinningResult, Integer> counts = new EnumMap<>(WinningResult.class);

    public LottoStatistics(List<Lotto> lottoNumbers, WinningLotto winningLotto){
        for(Lotto lotto : lottoNumbers){
            WinningResult winningResult = winningLotto.calculateWinningResult(lotto);
            if(winningResult == WinningResult.MISS) continue;
            counts.merge(winningResult, 1, Integer::sum);
        }
    }

    public int getCount(WinningResult winningResult){
        return counts.getOrDefault(winningResult, 0);
    }
}
