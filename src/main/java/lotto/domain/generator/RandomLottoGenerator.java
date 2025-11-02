package lotto.domain.generator;

import lotto.domain.Lotto;

import java.util.List;
import java.util.stream.Stream;

import static camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange;

public class RandomLottoGenerator implements LottoGenerator {
    @Override
    public List<Lotto> generate(int lottoCount) {
        return Stream.generate(this::generateLotto)
                .limit(lottoCount)
                .toList();
    }

    private Lotto generateLotto() {
        return Lotto.from(pickUniqueNumbersInRange(1, 45, 6));
    }
}
