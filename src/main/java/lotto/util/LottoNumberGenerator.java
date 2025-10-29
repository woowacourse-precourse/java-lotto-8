package lotto.util;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

import static lotto.service.LottoConfig.*;

public class LottoNumberGenerator {
    public static List<Integer> generateLottoNumber() {
        return Randoms.pickUniqueNumbersInRange(STARTING_NUMBER, ENDING_NUMBER, LOTTO_NUMBER_AMOUNT)
                .stream().sorted().toList();
    }
}
