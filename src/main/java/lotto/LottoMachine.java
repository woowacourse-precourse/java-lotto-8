package lotto;

import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;

import camp.nextstep.edu.missionutils.Randoms;

public class LottoMachine {

    public LottoMachine(){}

    public List<Lotto> generateLottos(int money){

        List<Lotto> lottos = new ArrayList<>();
        int count = money / 1000;

        validate(money);

        for(int i=0; i<count; i++){
            lottos.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }

        return lottos;
    }

    private void validate(int money) {
        if(money % 1000 != 0){
            throw new IllegalArgumentException("[ERROR] 금액은 1000원 단위로 입력해야 합니다..");
        }
    }
}
