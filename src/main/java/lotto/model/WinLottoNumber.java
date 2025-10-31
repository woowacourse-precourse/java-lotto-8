package lotto.model;

import java.util.ArrayList;
import java.util.List;

public class WinLottoNumber {
    private final Lotto lotto;
    private int bonusNumber;

    public WinLottoNumber(Lotto lotto, int bonusNumber) {
        this.lotto = lotto;
    }

    private void validate(List<Integer> winningNumbers) {
        Lotto lotto = new Lotto(winningNumbers);
    }
}
