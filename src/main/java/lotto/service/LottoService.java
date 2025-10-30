package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import java.util.ArrayList;
import java.util.List;

public class LottoService {

    static final int LOTTO_PRICE = 1000;

    public static int calculateLottoCount(int money){
        return money / LOTTO_PRICE;
    }

    public static Lotto generateLottoNumbers(){
        return new Lotto(new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
    }

    public static List<Lotto> generateLottoNumbers(int lottoCount){
        List<Lotto> lottoList = new ArrayList<>();
        for(int i = 0; i < lottoCount; i++){
            lottoList.add(generateLottoNumbers());
        }
        return lottoList;
    }
}