package lotto.domain.ticket;

import java.util.Collections;
import java.util.List;

public class Lottos {

    private final List<Lotto> tickets;

    public Lottos(List<Lotto> tickets) {
        validate(tickets);
        this.tickets = tickets;
    }

    private void validate(List<Lotto> tickets) {
        if (tickets == null || tickets.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 구매한 로또가 없습니다.");
        }
    }

    public List<Lotto> tickets() {
        return Collections.unmodifiableList(tickets);
    }

    public int size() {
        return tickets.size();
    }

    @Override
    public String toString() {
        return tickets.toString();
    }
}
