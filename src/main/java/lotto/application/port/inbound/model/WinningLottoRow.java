package lotto.application.port.inbound.model;

import java.util.List;

public record WinningLottoRow(List<Integer> numbers, int bonusNumber) {
    public WinningLottoRow {
        numbers = List.copyOf(numbers);
    }
}
