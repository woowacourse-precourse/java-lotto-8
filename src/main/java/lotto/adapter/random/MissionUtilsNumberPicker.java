package lotto.adapter.random;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import lotto.port.random.NumberPickerPort;

public final class MissionUtilsNumberPicker implements NumberPickerPort {
    private static final int MIN = 1;
    private static final int MAX = 45;
    private static final int COUNT = 6;

    @Override
    public List<Integer> pickSix() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(MIN, MAX, COUNT);
        return List.copyOf(numbers);
    }
}
