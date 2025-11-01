package lotto.service;

import java.util.List;
import java.util.ArrayList;

import camp.nextstep.edu.missionutils.Randoms;

import lotto.domain.Money;
import lotto.domain.LottoNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoTickets;

public class LottoGenerator {
    public LottoTickets generate(Money purchaseAmount) {
        int ticketCount = purchaseAmount.calculateLottoCount();

        List<Lotto> generatedLottos = new ArrayList<>();
        for (int i = 0; i < ticketCount; i++) {
            generatedLottos.add(generateSingleLotto());
        }

        return new LottoTickets(generatedLottos);
    }

    private Lotto generateSingleLotto() {
        List<Integer> randomNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        List<LottoNumber> lottoNumbers = new ArrayList<>();

        for (Integer number : randomNumbers) {
            lottoNumbers.add(new LottoNumber(number));
        }

        return new Lotto(lottoNumbers);
    }
}
