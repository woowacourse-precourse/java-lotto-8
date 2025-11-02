package lotto.service;

import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;

import lotto.domain.Money;
import lotto.domain.LottoNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoTickets;

public class LottoGenerator {
    public LottoTickets generate(Money purchaseAmount) {
        int ticketCount = purchaseAmount.calculateLottoCount();

        List<Lotto> generatedLottos = IntStream.range(0, ticketCount)
                .mapToObj(i -> generateSingleLotto())
                .collect(Collectors.toList());

        return new LottoTickets(generatedLottos);
    }

    private Lotto generateSingleLotto() {
        List<Integer> randomNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);

        List<LottoNumber> lottoNumbers = randomNumbers.stream()
                .map(LottoNumber::new)
                .collect(Collectors.toList());

        return new Lotto(lottoNumbers);
    }
}
