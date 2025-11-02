package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.domain.LottoTickets;
import lotto.domain.value.Money;

import java.util.ArrayList;
import java.util.List;

public class LottoMachine {
    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;

    public Lotto issueLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                MIN_LOTTO_NUMBER,
                MAX_LOTTO_NUMBER,
                LOTTO_NUMBER_COUNT
        );
        return new Lotto(numbers);
    }

    public LottoTickets issueMultipleLottos(Money money) {
        int count = money.calculateLottoCount();
        List<Lotto> tickets = generateLottos(count);
        return new LottoTickets(tickets);
    }

    private List<Lotto> generateLottos(int count) {
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            tickets.add(issueLotto());
        }
        return tickets;
    }
}
