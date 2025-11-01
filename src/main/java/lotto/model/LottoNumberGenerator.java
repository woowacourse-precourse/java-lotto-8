package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class LottoNumberGenerator {
    public List<Lotto> generator(int count) {
        List<Lotto> generated = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6)
                                            .stream()
                                            .sorted()
                                            .toList();
            generated.add(new Lotto(numbers));
        }
        return generated;
    }
}
