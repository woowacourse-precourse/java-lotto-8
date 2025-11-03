package lotto.generator;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class RandomLottoNumberGenerator implements LottoNumberGenerator{
    private final static int MAX_NUMBER = 45;
    private final static int MIN_NUMBER = 1;
    private final static int NUMBER_COUNT = 6;

    @Override
    public List<Integer> generateLottoNumbers() {
        return Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, NUMBER_COUNT);
    }
}
