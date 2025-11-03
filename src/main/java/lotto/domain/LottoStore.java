package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class LottoStore {
    private static final int LOTTO_PRICE = 1000;
    private final List<Lotto> lottos;

    // 테스트용 생성자 추가
    public LottoStore(int purchaseAmount) {
        this.lottos = LottoNumberGenerator.generateLottos(purchaseAmount / 1000);
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    public static List<Lotto> buyLottos(int purchaseAmount) {
        int count = purchaseAmount / LOTTO_PRICE;
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            lottos.add(new Lotto(LottoNumberGenerator.generate()));
        }

        return lottos;
    }
}
