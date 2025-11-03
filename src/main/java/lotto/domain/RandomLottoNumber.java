package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.Collections;
import java.util.List;

public class RandomLottoNumber {
    private static final int START_LOTTO_NUMBER = 1;
    private static final int END_LOTTO_NUMBER = 45;
    private static final int AMOUNT_LOTTO_NUMBER = 6;

    public List<Integer> getLottoNumbers(){
        List<Integer> randomLottoNumber =  Randoms.pickUniqueNumbersInRange(START_LOTTO_NUMBER, END_LOTTO_NUMBER, AMOUNT_LOTTO_NUMBER);
        Collections.sort(randomLottoNumber);
        return randomLottoNumber;
    }
}