package lotto.service.issuer;

import static camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange;

import java.util.List;

public class LottoNumberGenerator {

    private static final int START = 1;
    private static final int END = 45;
    private static final int SIZE = 6;

    public List<Integer> generateRandomLottoNumbers() {
        return pickUniqueNumbersInRange(START, END, SIZE);
    }
}
