package lotto;

import java.util.List;

public class OutputView {
    public static void viewRandomTicket(int ticketCount, List<Lotto> lottos){
        System.out.println(ticketCount+"개를 구매하였습니다.");
        for(Lotto lotto:lottos){
            System.out.println(lotto.getNumbers());
        }
    }
}
