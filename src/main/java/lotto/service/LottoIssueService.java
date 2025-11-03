package lotto.service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lotto.domain.Lotto;
import lotto.domain.LottoTicket;
import lotto.domain.Money;
import lotto.util.RandomNumbersGenerator;

public class LottoIssueService {

    public LottoTicket issueLottoTicket(Money money) {
        int lottoCount = money.calculateLottoCount();
        List<Lotto> lottos = issueLottos(lottoCount);
        return LottoTicket.of(lottos);
    }

    private List<Lotto> issueLottos(int count) {
        return IntStream.range(0, count)
                .mapToObj(i -> issueLotto())
                .collect(Collectors.toList());
    }

    private Lotto issueLotto() {
        List<Integer> lottoNumbers = RandomNumbersGenerator.generate();
        return new Lotto(lottoNumbers);
    }
}
