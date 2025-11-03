package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import lotto.domain.Lotto;
import lotto.domain.LottoPrize;
import lotto.domain.WinningNumbers;
import lotto.dto.LottoResult;
import lotto.dto.Lottos;

public class LottoService {

    private final static int LOTTO_PRICE = 1_000;

    public Lottos issueLottos(int amount){
        int lottoCount = getLottoCount(amount);
        List<Lotto> lottos = IntStream.range(0, lottoCount)
            .mapToObj(number -> createLotto())
            .toList();

        return Lottos.create(lottos);
    }

    public LottoResult getLottoResult(Lottos lottos, WinningNumbers winningNumbers) {
        return LottoResult.create(lottos.value().stream()
            .map(winningNumbers::matchedResult)
            .filter(lottoPrize -> !LottoPrize.NONE.equals(lottoPrize))
            .toList());
    }

    private Lotto createLotto(){
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(numbers);
    }

    private int getLottoCount(int amount){
        return amount / LOTTO_PRICE;
    }
}
