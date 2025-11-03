package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class LottoStore {

    public List<Lotto> buyLottos(Integer money){
        int sum = money / 1000;
        List<Lotto> lottos = new ArrayList<>();
        for(int i=0;i<sum;i++){
            Lotto temp = generateLotto();
            lottos.add(temp);
        }
        return lottos;
    }

    private Lotto generateLotto(){
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(numbers.stream()
                .sorted()
                .toList());
    }
}
