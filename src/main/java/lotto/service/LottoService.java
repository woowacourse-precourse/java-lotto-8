package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoService {

    public void validateCost(int cost){
        if(cost%1000 != 0){
            throw new IllegalArgumentException("1,000원 단위로 입력해주세요.");
        }
    }

    public List<Lotto> generateLottos(int cost){
        int count = cost/1000;
        List<Lotto> lottos = new ArrayList<>();
        for(int i=0; i<count; i++){
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            validateNumber(numbers);
            lottos.add(new Lotto(numbers));
        }
        return lottos;
    }

    public void validateNumber(List<Integer> numbers){
        for(Integer number : numbers){
            if(number < 1 || number > 45){
                throw new IllegalArgumentException("로또 번호가 유효한 범위가 아닙니다.");
            }
        }
    }
}
