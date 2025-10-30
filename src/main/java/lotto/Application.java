package lotto;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        //구입 금액 입력
        int ticketCount = InputView.readPurchaseAmount();

        //로또 리스트 생성
        List<Lotto> lottos = Lotto.createRandomTicket(ticketCount);
        OutputView.viewRandomTicket(ticketCount,lottos);
    }

}
