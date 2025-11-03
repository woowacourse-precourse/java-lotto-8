package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class LottoMachine {
    private static final int MAX_PURCHASE_LIMIT = 2_000_000_000;

    public List<Lotto> buyLottos(int amount) {
        validateAmount(amount);
        int ticketCount = calculateTicketCount(amount);
        return createLottos(ticketCount);
    }

    private List<Lotto> createLottos(int ticketCount) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < ticketCount; i++) {
            lottos.add(Lotto.createOneLottoTicket());
        }
        return lottos;
    }

    private void validateAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 0원보다 커야 합니다.");
        }
        if (amount > MAX_PURCHASE_LIMIT) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 20억 이하만 가능합니다.");
        }
        if (amount % LottoRule.ONE_LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위로 가능합니다.");
        }
    }

    private int calculateTicketCount(int amount) {
        return amount / LottoRule.ONE_LOTTO_PRICE;
    }
}
