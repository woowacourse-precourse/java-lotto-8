package lotto.domain.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.model.Lotto;
import lotto.domain.model.LottoTickets;
import lotto.util.LottoConstants;

import java.util.List;
import java.util.stream.IntStream;

public class LottoGenerator {

    public Lotto generate() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LottoConstants.LOTTO_MIN_NUMBER,
                LottoConstants.LOTTO_MAX_NUMBER,
                LottoConstants.LOTTO_NUMBER_SIZE
        );
        return new Lotto(numbers);
    }

    public LottoTickets generateMultiple(int purchaseAmount) {
        int count = purchaseAmount / LottoConstants.LOTTO_PRICE;

        List<Lotto> lottoList = IntStream.range(0, count)
                .mapToObj(i -> generate())
                .toList();

        return new LottoTickets(lottoList);
    }
}
