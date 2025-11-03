package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class LottoWallet {

    private List<Lotto> myLottery = new ArrayList<>();

    private int round;

    public LottoWallet(int money){
        this.round = money / 1000;
        initLottery();
    }

    public void initLottery(){
        for(int i = 0 ; i < round; i ++){
            List<Integer> lottery = Randoms.pickUniqueNumbersInRange(0, 45 , 6);
            myLottery.add(new Lotto(lottery));
        }
    }

    public List<Lotto> getMyLottery() {
        return myLottery;
    }

}
