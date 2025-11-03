package model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.Lotto;
import lotto.LottoStaticNumber;
import lotto.Lottos;

public class LottosGenerator {
    public static Lottos generate(int ticketCount) {
        List<Lotto> lottos = new ArrayList<Lotto>(ticketCount);

        for (int i = 0; i < ticketCount; i++) {
            Lotto tempLotto = new Lotto(pickRandomNumbers(LottoStaticNumber.MINIMUM_NUMBER.value(),
                    LottoStaticNumber.MAXIMUM_NUMBER.value(), LottoStaticNumber.LOTTO_SIZE.value()));
            lottos.add(tempLotto);
        }

        return new Lottos(lottos);
    }

    private static List<Integer> pickRandomNumbers(int min, int max, int count) {
        return Randoms.pickUniqueNumbersInRange(min, max, count);
    }
}
