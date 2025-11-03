package lotto.domain;

import java.util.ArrayList;
import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

public class LottoGenerator {
    private LottoGenerator() {}

    private static List<Integer> getRandomNumbers() {
        return Randoms.pickUniqueNumbersInRange(
            LottoConfig.MIN_LOTTO_NUMBER,
            LottoConfig.MAX_LOTTO_NUMBER,
            LottoConfig.LOTTO_SIZE
        );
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
