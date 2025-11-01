package lotto.adapter.random;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lotto.port.random.NumberPickerPort;

public final class MissionUtilsNumberPicker implements NumberPickerPort {
    @Override
    public List<Integer> pickSix() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        // 미션 요구: 오름차순 정렬 출력 → 여기서 정렬해 두면 소비측이 단순해짐
        // TODO: 책임 분배 점검하기
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        return copy;
    }
}
