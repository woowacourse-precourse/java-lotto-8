package lotto.controller;

import java.util.List;
import lotto.model.Lotto;

public record LottoDto(List<Integer> numbers) {

    public static LottoDto fromLotto(Lotto lotto) {
        return new LottoDto(lotto.getNumbers());
    }

    public Lotto toLotto() {
        return new Lotto(numbers());
    }
}
