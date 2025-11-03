package lotto.dto;

import java.util.List;
import lotto.domain.lotto.Lotto;

public record LottoInfo(List<Integer> lottoNumbers) {

    public static LottoInfo from(Lotto lotto) {
        return new LottoInfo(lotto.getNumbers());
    }

    public static List<LottoInfo> from(List<Lotto> lottos) {
        return lottos.stream()
                .map(LottoInfo::from)
                .toList();
    }
}
