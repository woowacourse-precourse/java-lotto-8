package lotto.util;

import java.util.List;
import lotto.domain.Lotto;

public class OutputHandler {
    
    public static void printPurchased(List<Lotto> lottos){
        System.out.println(lottos.size() +"개를 구매했습니다.");
        for(Lotto l : lottos){
            System.out.println(l.getNumbers().toString());
        }
    }
}
