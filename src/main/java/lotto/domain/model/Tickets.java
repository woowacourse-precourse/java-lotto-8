package lotto.domain.model;

import lotto.constants.ErrorMessages;
import lotto.domain.model.support.TicketSupplier;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Tickets {
    private static final int MIN_GENERATE_COUNT = 0;

    private final List<Lotto> numbers;

    private Tickets(List<Lotto> numbers) {
        this.numbers = Collections.unmodifiableList(new ArrayList<>(numbers));
    }

    public static Tickets from(List<Lotto> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException(ErrorMessages.TICKETS_NULL);
        }
        return new Tickets(numbers);
    }

    public static Tickets generate(int count, TicketSupplier supplier) {
        if (count < MIN_GENERATE_COUNT) {
            throw new IllegalArgumentException(ErrorMessages.COUNT_NEGATIVE);
        }
        if (supplier == null ) {
            throw new IllegalArgumentException(ErrorMessages.SUPPLIER_NULL);
        }
        List<Lotto> list = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            list.add(supplier.issue());
        }
        return new Tickets(list);
    }

    public int getTicketsSize() {
        return numbers.size();
    }

    // 변경 불가 리스트 반환
    public List<Lotto> asList() {
        return numbers;
    }
}
