package lotto.domain;

import java.util.ArrayList;
import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

public class LottoGenerator {
    private final static int START_RANDOM_NUMBER = 1;
    private final static int END_RANDOM_NUMBER = 45;
    private final static int NUMBER_LEN = 6;

    private LottoGenerator() {}

    private static List<Integer> getRandomNumbers() {
        return Randoms.pickUniqueNumbersInRange(START_RANDOM_NUMBER, END_RANDOM_NUMBER, NUMBER_LEN);
    }

    public static List<List<Integer>> getLottoTickets(int count) {
        List<List<Integer>> lottoTickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            List<Integer> randomNumbers = getRandomNumbers();
            lottoTickets.add(randomNumbers);
        }
        return lottoTickets;
    }
}
