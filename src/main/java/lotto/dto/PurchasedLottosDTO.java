package lotto.dto;

import java.util.List;

public record PurchasedLottosDTO(List<LottoDTO> lottos) {
    public int getAmount() {
        return lottos.size();
    }
}
