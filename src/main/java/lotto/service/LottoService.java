package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.model.Lotto;
import lotto.model.LottoResult;

import java.util.ArrayList;
import java.util.List;

public class LottoService {

    public List<Lotto> generateLotto(int purchaseCount) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < purchaseCount; i++) {
            List<Integer> numbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
            numbers.sort(Integer::compareTo);
            lottos.add(new Lotto(numbers));
        }
        return lottos;
    }

    public LottoResult calculateResult(List<Lotto> lottos, int[] winningNumbers, int bonusNumber) {
        LottoResult result = new LottoResult(lottos.size());
        for (Lotto lotto : lottos) {
            int match = lotto.matchCount(winningNumbers);
            boolean bonus = lotto.contains(bonusNumber);

            if (match == 6) result.incrementFirst();
            else if (match == 5 && bonus) result.incrementSecond();
            else if (match == 5) result.incrementThird();
            else if (match == 4) result.incrementFourth();
            else if (match == 3) result.incrementFifth();
        }
        return result;
    }
}
