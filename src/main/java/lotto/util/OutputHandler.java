package lotto.util;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
public class OutputHandler {
    
    public static void printPurchased(List<Lotto> lottos){
        System.out.println(lottos.size() +"개를 구매했습니다.");
        for(Lotto l : lottos){
            System.out.println(l.getNumbers().toString());
        }
    }
    public static void printResult(LottoResult result){
        System.out.println("\n당첨 통계");
        System.out.println("---");
        System.out.println(result.toSummaryLines());
    }
}
