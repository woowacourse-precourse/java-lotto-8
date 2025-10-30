package lotto.adapter.random;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.port.random.NumberPickerPort;

import java.util.List;
import java.util.stream.Collectors;

public class MissionUtilsNumberPicker implements NumberPickerPort {
    @Override
    public List<Integer> pickSixUnique() {
        // MissionUtils가 이미 "서로 다른 6개"를 보장
        return Randoms.pickUniqueNumbersInRange(1, 45, 6)
                .stream()
                .sorted()
                .collect(Collectors.toList());
    }
}
