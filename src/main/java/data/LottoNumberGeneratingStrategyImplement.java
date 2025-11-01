package data;

import camp.nextstep.edu.missionutils.Randoms;
import data.strategy.LottoNumberGeneratingStrategy;

import java.util.List;

public class LottoNumberGeneratingStrategyImplement implements LottoNumberGeneratingStrategy {
    @Override
    public List<Integer> generate() {
        return List.copyOf(Randoms.pickUniqueNumbersInRange(1,45, 6));
    }
}
