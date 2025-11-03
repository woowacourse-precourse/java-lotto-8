package lotto.domain.service;

import java.util.List;
import java.util.stream.IntStream;
import lotto.domain.model.Lotto;
import lotto.domain.model.Lottos;
import lotto.port.random.NumberPickerPort;

public final class LottoGenerator {
    private static final String MSG_COUNT = "구매 장수는 1장 이상이어야 합니다.";

    private final NumberPickerPort picker;

    public LottoGenerator(NumberPickerPort picker) {
        this.picker = picker;
    }

    public Lottos generate(int count) {
        requirePositiveCount(count);
        List<Lotto> tickets = IntStream.range(0, count)
                .mapToObj(i -> new Lotto(picker.pickSix()))
                .toList(); // Java 16+ 불변 리스트
        return Lottos.of(tickets);
    }

    private void requirePositiveCount(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException(MSG_COUNT);
        }
    }
}
