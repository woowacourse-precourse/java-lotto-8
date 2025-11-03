package lotto.service.generator;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lotto.domain.lotto.LottoAttribute;

public class RandomLottoNumberPicker implements LottoNumberPicker {
    @Override
    public List<Integer> getLottoNumberList() {
        ArrayList<Integer> mutableNumbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(
            LottoAttribute.MIN.getValue(),
            LottoAttribute.MAX.getValue(),
            LottoAttribute.COUNT.getValue()
        ));
        Collections.sort(mutableNumbers);
        return mutableNumbers;
    }
}
