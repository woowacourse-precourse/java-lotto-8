package lotto.dto;

import java.util.List;
import lotto.domain.Lottos;

public record LottosResult(List<LottoResult> purchasedLottos) {

    public static LottosResult from(Lottos lottos) {
        List<LottoResult> results = lottos.getLottos().stream()
                .map(LottoResult::from)
                .toList();
        return new LottosResult(results);
    }

    public LottosResult {
        purchasedLottos = List.copyOf(purchasedLottos);
    }
}
