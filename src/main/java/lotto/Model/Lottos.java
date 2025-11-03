package lotto.Model;

import static lotto.Constant.LottoConstant.*;

import java.util.List;
import java.util.stream.Stream;
import lotto.Utils.RandomsUtil;

public class Lottos {
    private List<Lotto> lottos;
    private RandomsUtil randomsUtil = new RandomsUtil();

    public Lottos(int count) {
        this.lottos = generateLottos(count);
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    private List<Lotto> generateLottos(int count) {
        return Stream.of(new Lotto[count])
            .map(ignored -> generateLotto())
            .toList();
    }

    private Lotto generateLotto() {
        return new Lotto(randomsUtil.pickUniqueNumbersInRange(
            MIN_LOTTO_NUMBER.getValue(),
            MAX_LOTTO_NUMBER.getValue(),
            LOTTO_NUMBER_COUNT.getValue()));
    }

    public List<Rank> getRanks(List<Integer> winningNumbers, int bonusNumber) {
        return lottos.stream()
            .map(lotto -> lotto.getRank(winningNumbers, bonusNumber))
            .toList();
    }
}
