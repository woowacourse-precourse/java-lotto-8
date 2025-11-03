package lotto.application;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.application.required.NumberGenerator;
import lotto.domain.Lotto;
import lotto.domain.PayAmount;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static lotto.domain.LottoConstants.*;

public class LottoMachine {

    NumberGenerator numberGenerator;

    public LottoMachine(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    private int calculateNumberOfLotteries(PayAmount payAmount) {
        return payAmount.value()/LOTTO_PRICE;
    }

    public List<Lotto> publishLotteries(PayAmount payAmount) {
        int count = calculateNumberOfLotteries(payAmount);
        List<Lotto> all_lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            List<Integer> marked_numbers = numberGenerator.generate()
                    .stream().sorted().collect(Collectors.toList());
            all_lottos.add(new Lotto(marked_numbers));
        }
        return all_lottos;
    }
}