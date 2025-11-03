package lotto.Model.Service;

import lotto.Model.Constants.LottoConstants;

import java.util.List;

import static camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange;

public class NumberGenerator {

    public static List<Integer> generateNumbers() {
        return pickUniqueNumbersInRange(
                LottoConstants.START_NUMBER, LottoConstants.END_NUMBER, LottoConstants.LOTTO_NUMBER_COUNT);
    }

}
