package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.util.Validator;

import java.util.ArrayList;
import java.util.List;

public class LottoStore {
    private final int totalAmount;
    private final int ticketCount;

    public LottoStore(int totalAmount) {
        Validator.validatePurchaseAmount(totalAmount);
        this.totalAmount = totalAmount;
        this.ticketCount = totalAmount / 1000;
    }

    public List<Lotto> publish() {
        List<Lotto> ticket = new ArrayList<>();
        for (int i = 0; i < ticketCount; i++) {
            List<Integer> number = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            ticket.add(new Lotto(number));
        }
        return ticket;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public int getTicketCount() {
        return ticketCount;
    }
}
