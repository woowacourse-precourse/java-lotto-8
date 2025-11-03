package lotto.dto;

import java.util.List;
import lotto.domain.Lotto;

public record LottoResult(List<Integer> numbers) {

    public static LottoResult from(Lotto lotto) {
        return new LottoResult(lotto.getNumbers());
    }

    public LottoResult {
        numbers = List.copyOf(numbers);
    }
}
