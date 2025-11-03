package lotto.common.snapshot;

import java.util.List;
import java.util.stream.Collectors;
import lotto.model.Lotto;

public record LottoListSnapshot(List<Lotto> lottos) {
    public String formattedList() {
        return lottos.stream()
                .map(lotto -> lotto.numbers().stream()
                        .sorted()
                        .map(String::valueOf)
                        .collect(Collectors.joining(", ", "[", "]")))
                .collect(Collectors.joining("\n"));
    }
}
