package lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import camp.nextstep.edu.missionutils.Randoms;

public class LottoMachine {

    public List<Lotto> purchaseLotto(int purchasePrice){
        int tryCnt = purchasePrice/1000;

        List<Lotto> lottoList = new ArrayList<>();
        for(int i=0; i<tryCnt; i++){
            lottoList.add(buyLotto());
        }

        return lottoList;
    }

    private Lotto buyLotto() {
        List<Integer> num = Randoms.pickUniqueNumbersInRange(1, 45, 6);

        List<Integer> sortedNum = num.stream()
                .sorted()
                .collect(Collectors.toList());

        return new Lotto(sortedNum);
    }
}
