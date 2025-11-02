package lotto.domain;

import java.util.List;
import lotto.exception.WinningLottoError;

public class LottoTickets {

    private final List<Lotto> tickets;

    public LottoTickets(List<Lotto> tickets) {
        validate(tickets);
        this.tickets = List.copyOf(tickets);
    }

    public List<Lotto> getTickets() {
        return tickets;
    }
    
    private void validate(List<Lotto> tickets) {
        validateLottoAndBonusNumberNotNull(tickets);
    }

    private static void validateLottoAndBonusNumberNotNull(List<Lotto> tickets) {
        if (tickets == null) {
            throw new IllegalArgumentException(WinningLottoError.LOTTO_NULL_INVALID.getMessage());
        }
    }
}
