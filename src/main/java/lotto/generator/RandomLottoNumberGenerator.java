package lotto.generator;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.common.LottoConstraint;

import java.util.List;

public class RandomLottoNumberGenerator implements LottoNumberGenerator{

    @Override
    public List<Integer> generateLottoNumbers() {
        return Randoms.pickUniqueNumbersInRange(
                LottoConstraint.MIN_NUMBER.getValue(),
                LottoConstraint.MAX_NUMBER.getValue(),
                LottoConstraint.WINNING_NUMBER_SIZE.getValue());
    }
}
