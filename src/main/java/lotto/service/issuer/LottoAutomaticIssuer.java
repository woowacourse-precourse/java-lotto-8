package lotto.service.issuer;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.Lotto;

public class LottoAutomaticIssuer implements LottoIssuer {

    private final LottoNumberGenerator generator;

    public LottoAutomaticIssuer(LottoNumberGenerator generator) {
        this.generator = generator;
    }

    @Override
    public List<Lotto> issue(int money) {
        List<Lotto> issuedLottos = new ArrayList<>();
        int lottoAmount = money / 1000;

        for (int i = 0; i < lottoAmount; i++) {
            List<Integer> numbers = generator.generateRandomLottoNumbers();

            List<Integer> sortedNumbers = new ArrayList<>(numbers);
            sortedNumbers.sort(Integer::compareTo);

            issuedLottos.add(new Lotto(sortedNumbers));
        }

        return issuedLottos;
    }
}
