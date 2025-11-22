package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoGenerator {
    public Lotto generate() {
        // 1. Randoms API로 번호 생성 (불변 리스트일 가능성 있음)
        List<Integer> randomNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);

        // 2. 새로운 ArrayList에 복사하여 변경 가능한 리스트를 만듦
        List<Integer> numbers = new ArrayList<>(randomNumbers);

        // 3. 복사된 리스트 정렬 (이제 UnsupportedOperationException 발생하지 않음)
        Collections.sort(numbers);

        // 4. Lotto 객체 생성
        return new Lotto(numbers);
    }
}