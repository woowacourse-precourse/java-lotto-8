package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.Result;
import lotto.domain.WinningNumbers;

import java.util.ArrayList;
import java.util.List;

public class LottoService {

    private static final int PRICE = 1_000;

    public List<Lotto> issue(int amount) {
        validateAmount(amount);
        int count = amount / PRICE;
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            tickets.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }
        return tickets;
    }

    private void validateAmount(int amount) {
        if (amount < PRICE || amount % PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위의 양의 정수입니다.");
        }
    }

    public Result evaluate(List<Lotto> tickets, WinningNumbers winning) {
        Result result = new Result();
        for (Lotto t : tickets) {
            int match = winning.countMatches(t);
            boolean bonus = winning.bonusMatched(t);
            result.add(Rank.of(match, bonus));
        }
        return result;
    }
}
