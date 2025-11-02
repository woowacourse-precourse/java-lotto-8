package lotto.adapter.random;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lotto.port.random.NumberPickerPort;

public final class MissionUtilsNumberPicker implements NumberPickerPort {
    @Override
    public List<Integer> pickSix() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }
}
