package lotto.dto.response;

import lotto.domain.lotto.Lottos;

public record PurchaseResultResponseDto(
    long numberOfLottoCount,
    Lottos lottos
) {
}
