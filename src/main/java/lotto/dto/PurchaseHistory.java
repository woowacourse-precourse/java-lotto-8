package lotto.dto;

import lotto.domain.Lotto;

import java.util.List;

public record PurchaseHistory(
        int amount,
        List<Lotto> lottoList
) {
}
