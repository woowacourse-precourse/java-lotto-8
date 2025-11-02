package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lotto.common.LottoConstants;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.Money;
import lotto.domain.WinningNumbers;

public class LottoService {
    public Lottos purchaseLottos(Money money) {
        int count = money.calculateLottoCount();
        List<Lotto> lottos = generateLottos(count);
        return new Lottos(lottos);
    }

    private List<Lotto> generateLottos(int count) {
        return IntStream.range(0, count)
                .mapToObj(i -> generateLotto())
                .collect(Collectors.toList());
    }

    private Lotto generateLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LottoConstants.LOTTO_NUMBER_MIN,
                LottoConstants.LOTTO_NUMBER_MAX,
                LottoConstants.LOTTO_NUMBER_COUNT
        );
        return new Lotto(numbers);
    }

    public LottoResult calculateResult(Lottos lottos, List<Integer> winningNumbers, int bonusNumber) {
        WinningNumbers winning = new WinningNumbers(winningNumbers, bonusNumber);
        return lottos.calculateResult(winning);
    }
}