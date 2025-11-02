package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class LottoMachine {
    public static final int PRICE = 1_000;

    public List<Lotto> generateLottos(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("[ERROR] 구매 장수는 1장 이상이어야 합니다.");
        }
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            lottos.add(new Lotto(numbers));
        }
        return lottos;
    }
}
