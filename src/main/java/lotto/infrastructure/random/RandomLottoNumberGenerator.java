package lotto.infrastructure.random;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.application.port.outbound.LottoNumberGenerator;

import java.util.List;

public class RandomLottoNumberGenerator implements LottoNumberGenerator {
    private static final int START_NUMBER = 1;
    private static final int END_NUMBER = 45;
    private static final int MAXIMUM_SIZE = 6;

    @Override
    public List<Integer> generate() {
        return Randoms.pickUniqueNumbersInRange(START_NUMBER, END_NUMBER, MAXIMUM_SIZE);
    }
}
