package lotto.view;

import lotto.Lotto;

import java.util.Collections;
import java.util.List;

public class OutputView {

    public void printLottos(List<Lotto> lottos){
        int size = lottos.size();
        System.out.println(size+"개를 구매했습니다.");

        for(Lotto lotto : lottos){
            Collections.sort(lotto.getNumbers());
            System.out.println(lotto.getNumbers());
        }
        System.out.println();
    }


}
