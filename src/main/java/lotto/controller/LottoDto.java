package lotto.controller;

import java.util.List;
import lotto.model.Lotto;

public record LottoDto(List<Integer> numbers) {
    /*LottoDto(List<Integer> numbers){
        this.numbers = numbers
    }*/

    // DTO로 포장하기
    public static LottoDto fromLotto(Lotto lotto) {
        return new LottoDto(lotto.getNumbers());
    }

    // Lotto로 포장풀기
    public Lotto toLotto() {
        return new Lotto(numbers());
    }
}
