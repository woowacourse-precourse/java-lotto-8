package lotto.domain;

import lotto.exception.InputError;
import lotto.exception.InvalidInputException;
import java.util.List;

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
            throw new InvalidInputException(InputError.TICKETS_NULL.getMessage());
        }
    }
}
