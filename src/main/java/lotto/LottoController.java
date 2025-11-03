package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class LottoController {

    private static final int LOTTO_PRICE = 1000;
    private final LottoView view = new LottoView();
    private final MoneyParser moneyParser = new MoneyParser();

    public void run() {
        int ticketCount = calculateTicketCount();
        List<Lotto> purchasedLottos = makeLottos(ticketCount);
        view.printPurchasedLottos(ticketCount, purchasedLottos);
    }

    private int calculateTicketCount() {
        while (true) {
            try {
                String input = view.promptPurchaseAmount();
                int money = moneyParser.parseMoney(input);
                return money / LOTTO_PRICE;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Lotto> makeLottos(int ticketCount) {
        List<Lotto> purchasedLottos = new ArrayList<>();

        while (ticketCount-- > 0) {
            purchasedLottos.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }
        return purchasedLottos;
    }
}