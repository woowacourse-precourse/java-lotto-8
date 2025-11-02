package lotto.io.processor;

import lotto.Lotto;

import java.util.List;

public class LottoOutputProcessor {

    public void printMessage(String message){
        System.out.println(message);
    }

    public void printLottos(List<Lotto> lottos){
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

}
