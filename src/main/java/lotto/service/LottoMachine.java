package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.*;
import java.util.*;
public class LottoMachine {
    public LottoBundle issue(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("[ERROR] 발행 수량이 올바르지 않습니다.");
        List<LottoTicket> list = new ArrayList<>();
        for (int i = 0; i < quantity; i++) list.add(new LottoTicket(new Lotto(pick())));
        return new LottoBundle(list);
    }


    private List<Integer> pick() {
        List<Integer> nums = Randoms.pickUniqueNumbersInRange(1, 45, 6);
//        Collections.sort(nums);
        return nums;
    }
}
