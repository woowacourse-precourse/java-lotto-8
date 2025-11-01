package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static lotto.model.LottoConstants.*;

public class LottoMachine {

    private int calculateNumberOfLotteries(int payAmount) {
        return payAmount/LOTTO_PRICE;
    }

    public List<Lotto> publishLotteries(int payAmount) {
        int count = calculateNumberOfLotteries(payAmount);
        List<Lotto> all_lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            List<Integer> marked_numbers = Randoms.pickUniqueNumbersInRange(LOTTO_START_NUMBER, LOTTO_LAST_NUMBER, 6)
                    .stream().sorted().collect(Collectors.toList());
            all_lottos.add(new Lotto(marked_numbers));
        }
        return all_lottos;
    }
}