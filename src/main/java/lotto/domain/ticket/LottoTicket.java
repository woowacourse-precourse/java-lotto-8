package lotto.domain.ticket;

public class LottoTicket {
    private static final int UNIT_OF_CASH = 1000;
    private static final int VALID_REMAINDER = 0;
    public final int cash;
    public final int ticket;

    public LottoTicket(int cash) {
        validateUnitOfCash(cash);
        this.cash = cash;
        ticket = cash / UNIT_OF_CASH;
    }

    private void validateUnitOfCash(int cash) {
        if (cash % UNIT_OF_CASH == VALID_REMAINDER) {
            return;
        }
        throw new LottoTicketError(LottoTicketError.NOT_VALID_UNIT_OF_CASH_MESSAGE, UNIT_OF_CASH);
    }
}
