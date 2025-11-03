package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoMachine {
    public List<Lotto> publish(int purchaseCount) {
        if(purchaseCount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 이상의 정수여야 합니다.");
        }

        // 구매 개수만큼 로또 번호 자동 발행
        List<Lotto> result = new ArrayList<>();
        for(int i=0; i<purchaseCount; i++) {
            List<Integer> nums = new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
            Collections.sort(nums);
            result.add(new Lotto(nums));
        }

        return result;
    }
}
