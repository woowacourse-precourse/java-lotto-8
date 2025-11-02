package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Money;

import java.util.ArrayList;
import java.util.List;

import static lotto.constant.MessageConstants.LOTTO_PURCHASE;
import static lotto.constant.Constants.*;

public class LottoNumberService {
    public Lottos createLottos(Money money){
        List<Lotto> lottos = new ArrayList<>();
        while (money.canBuyLotto()){
            money.buyLotto();
            Lotto randomLotto = createRandomNumbers();
            lottos.add(randomLotto);
        }
        return new Lottos(lottos);
    }

    private Lotto createRandomNumbers(){
        List<Integer> randomNumbers = Randoms.pickUniqueNumbersInRange(LOTTO_NUMBER_RANGE_START, LOTTO_NUMBER_RANGE_END, LOTTO_NUMBER_SIZE);
        ArrayList<Integer> lotto = new ArrayList<>(randomNumbers); //불변을 형변환하기 위해 형변환(요구사항 상 정렬 필요)
        return new Lotto(lotto);
    }
}
