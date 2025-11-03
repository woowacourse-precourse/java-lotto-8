package lotto.util;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.model.LottoFeature;

import java.util.List;

public final class RandomNumberPicker {

    private RandomNumberPicker() {
    }

    public static List<Integer> pickRandomNumberInRange() {
        return Randoms.pickUniqueNumbersInRange(LottoFeature.MIN_NUMBER, LottoFeature.MAX_NUMBER, LottoFeature.NUMBER_COUNT);
    }
}
