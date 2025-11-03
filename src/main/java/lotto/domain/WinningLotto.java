package lotto.domain;

import java.util.List;

public class WinningLotto {

    private final Lotto winningLotto;
    private final int bonus;

    public WinningLotto(List<Integer> numbers, int bonus) {
        //검증
        this.winningLotto = new Lotto(numbers);
        this.bonus = bonus;
    }
}
