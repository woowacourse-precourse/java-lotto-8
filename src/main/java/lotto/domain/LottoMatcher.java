package lotto.domain;

import java.util.HashMap;
import java.util.List;

public class LottoMatcher {

    public static  HashMap<Integer, Integer> match(List<Lotto> lottos, WinningLotto winningLotto) {
        HashMap<Integer, Integer> result = new HashMap<>();
        for (int i = 0; i < lottos.size(); i++) {
            int count = 0;
            Lotto lotto = lottos.get(i);
            List<Integer> numbers = lotto.getNumbers();
            for (int j = 0; j < numbers.size(); j++) {
                int number = numbers.get(j);
                if (winningLotto.getWinningNumber().getNumbers().contains(number)) {
                    count++;
                }
            }
            result.put(count, result.getOrDefault(count, 0) + 1);
        }
        return result;
    }
}
