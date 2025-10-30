package lotto.application.port.inbound.model;

import java.util.List;

public record LottoRow(List<Integer> numbers) {
    public LottoRow {
        numbers = List.copyOf(numbers);
    }
}
