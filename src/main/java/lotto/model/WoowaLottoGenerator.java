package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;

import java.util.List;

public class WoowaLottoGenerator extends LottoGenerator{
    private final int startInclusive;
    private final int endInclusive;
    private final int count;

    public WoowaLottoGenerator(int startInclusive, int endInclusive, int count){
        this.startInclusive = startInclusive;
        this.endInclusive = endInclusive;
        this.count = count;
    }

    @Override
    public Lotto generate(){
        return new Lotto(Randoms.pickUniqueNumbersInRange(startInclusive, endInclusive, count));
    }
}
