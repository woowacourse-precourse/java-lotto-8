package lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoChecker {
    private final WinningLotto winningLotto;

    public LottoChecker(WinningLotto winningLotto) {
        this.winningLotto = winningLotto;
    }

    public List<MatchResult> checker(List<Lotto> purchasedLottos) {
        return purchasedLottos.stream()
                .map(winningLotto::matchBonusNumber)
                .toList();
    }
}
