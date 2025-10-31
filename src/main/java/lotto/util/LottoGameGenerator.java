package lotto.util;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.amount.BuyAmount;
import lotto.domain.lotto.Lotto;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static lotto.domain.lotto.LottoRole.*;

public class LottoGameGenerator {

    public static List<Lotto> getLottoGameList(BuyAmount buyAmount) {

        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < buyAmount.buyLottoCount(); i++) {
            lottos.add(getRandomLottoNumber());
        }

        return List.copyOf(lottos);
    }

    private static Lotto getRandomLottoNumber() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LOTTO_NUMBER_MIN_RANGE.get(),
                LOTTO_NUMBER_MAX_RANGE.get(),
                LOTTO_FORMAT_COUNT.get());
        numbers.sort(Comparator.naturalOrder());
        return new Lotto(numbers);
    }
}
