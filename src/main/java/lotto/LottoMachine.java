package lotto;

import java.util.List;
import java.util.ArrayList;
import camp.nextstep.edu.missionutils.Randoms;

public class LottoMachine {

    public LottoMachine(){}

    public List<Lotto> generateLottos(int money){

        List<Lotto> lottos = new ArrayList<>();
        int count = money / 1000;

        for(int i=0; i<count; i++){
            lottos.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }

        return lottos;
    }

}
