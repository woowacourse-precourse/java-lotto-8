package lotto.domain;

import java.util.List;
import lotto.exception.WinningLottoError;

public class LottoBundle {

    private final List<Lotto> lottoBundle;

    public LottoBundle(List<Lotto> lottoBundle) {
        validate(lottoBundle);
        this.lottoBundle = List.copyOf(lottoBundle);
    }

    public List<Lotto> getLottoBundle() {
        return lottoBundle;
    }
    
    private void validate(List<Lotto> lottoBundle) {
        validateLottoAndBonusNumberNotNull(lottoBundle);
    }

    private static void validateLottoAndBonusNumberNotNull(List<Lotto> lottoBundle) {
        if (lottoBundle == null) {
            throw new IllegalArgumentException(WinningLottoError.LOTTO_NULL_INVALID.getMessage());
        }
    }
}
