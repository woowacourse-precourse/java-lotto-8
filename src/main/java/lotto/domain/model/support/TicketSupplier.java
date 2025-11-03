package lotto.domain.model.support;

import lotto.domain.model.Lotto;

@FunctionalInterface
public interface TicketSupplier {
    Lotto issue();
}
