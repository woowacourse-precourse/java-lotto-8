package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class LottosGenerator {

    public static Lottos generate(PurchasePrice purchasePrice) {

        int lottoCount = purchasePrice.calculateLottoCount();
        List<Lotto> lottos = new ArrayList<>();

        for (int count = 1; count <= lottoCount; count++) {
            List<Integer> numbers = LottoNumberGenerator.generateNumbersAsc();
            Lotto lotto = Lotto.of(numbers);
            lottos.add(lotto);
        }

        return Lottos.from(lottos);
    }
}
