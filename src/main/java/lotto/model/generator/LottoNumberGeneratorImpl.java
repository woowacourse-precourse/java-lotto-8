package lotto.model.generator;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.util.LottoConstants;

import java.util.List;

public class LottoNumberGeneratorImpl implements LottoNumberGenerator {

    @Override
    public List<Integer> generate() {
        return Randoms.pickUniqueNumbersInRange(LottoConstants.MIN, LottoConstants.MAX, LottoConstants.SIZE);
    }
}