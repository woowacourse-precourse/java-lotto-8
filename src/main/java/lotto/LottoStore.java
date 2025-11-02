package lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoStore {
    private static final int LOTTO_PRICE_UNIT = 1000;
    private final LottoGenerator generator = new LottoGenerator();

    public List<Lotto> issueLottos(int amount) {
        int count = amount / LOTTO_PRICE_UNIT;
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            lottos.add(generator.generate()); // Lotto 객체 사용
        }

        printIssuedLottos(lottos);
        return lottos;
    }

    private void printIssuedLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }
}
