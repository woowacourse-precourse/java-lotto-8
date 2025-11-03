package lotto.domain.factory;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.domain.lotto.Lotto;
import lotto.domain.ticket.LottoTicket;

public class LottoFactory {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int LOTTO_SIZE = 6;

    public LottoFactory() {
    }

    public List<Lotto> generateLotto(LottoTicket lottoTicket) {
        List<Lotto> purchaseLotto = new ArrayList<>();

        for (int i = 0; i < lottoTicket.ticket; i++) {
            List<Integer> generatedNumber = generateLottoNum();
            purchaseLotto.add(new Lotto(generatedNumber));
        }

        return purchaseLotto;
    }

    public Lotto generateWinningLotto(List<Integer> numbers) {
        return new Lotto(numbers);
    }

    private List<Integer> generateLottoNum() {
        return Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_SIZE);
    }

}
