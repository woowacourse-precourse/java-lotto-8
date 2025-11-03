package model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.Lotto;
import lotto.Lottos;

public class LottosGenerator {
    private static final int MAXIMUM = 45;
    private static final int MINIMUM = 1;
    private static final int LOTTO_SIZE = 6;

    public static Lottos generate(int ticketCount) {
        List<Lotto> lottos = new ArrayList<Lotto>(ticketCount);

        for (int i = 0; i < ticketCount; i++) {
            Lotto tempLotto = new Lotto(pickRandomNumbers(MINIMUM, MAXIMUM, LOTTO_SIZE));
            lottos.add(tempLotto);
        }

        return new Lottos(lottos);
    }

    private static List<Integer> pickRandomNumbers(int min, int max, int count) {
        return Randoms.pickUniqueNumbersInRange(min, max, count);
    }
}
