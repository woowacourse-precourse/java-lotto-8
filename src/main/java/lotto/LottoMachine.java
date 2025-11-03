package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

public class LottoMachine {
    public List<Lotto> issueLotto(int count) {
        ArrayList<Lotto> lottos = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            lottos.add(new Lotto(generateRandomNumbers()));
        }
        return lottos;
    }

    private List<Integer> generateRandomNumbers() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }

    public LottoResult checkLotto(List<Lotto> lottos, Set<Integer> winning, int bonusNum) {
        LottoResult result = new LottoResult();
        for (Lotto lotto : lottos) {
            int match = (int) lotto.getNumbers().stream().filter(winning::contains).count();
            boolean bonusFlag = (match == 5) && lotto.getNumbers().contains(bonusNum);
            Rank rank = Rank.of(match, bonusFlag);
            result.add(rank);
        }
        return result;
    }
}
