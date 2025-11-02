package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoBundle {

    private final List<Lotto> tickets = new ArrayList<>();

    public LottoBundle() {}

    public void add(Lotto lotto) {
        tickets.add(lotto);
    }

    public int value() {
        return tickets.size();
    }

    public List<Lotto> tickets() {
        return Collections.unmodifiableList(tickets);
    }
}
