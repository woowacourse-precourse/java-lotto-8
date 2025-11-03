package lotto.controller.dto;

import lotto.domain.Lottos;
import lotto.domain.Money;

public record LottosPurchase(
        Money money,
        Lottos lottos
) {
}