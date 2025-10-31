package lotto;

import java.util.List;

public class OutputView {
    public static void viewRandomLottos(int ticketCount, List<Lotto> lottos){
        System.out.println("\n"+ticketCount+"개를 구매하였습니다.");
        for(Lotto lotto:lottos){
            System.out.println(lotto.getNumbers());
        }
    }
}
