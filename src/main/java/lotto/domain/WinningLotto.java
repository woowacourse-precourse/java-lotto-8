package lotto.domain;

import java.util.List;

public class WinningLotto {

    private final Lotto winningLotto;
    private final LottoNumber bonusNumber;

    public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        this(new Lotto(winningNumbers), LottoNumber.of(bonusNumber));
    }

    public WinningLotto(Lotto winningLotto, LottoNumber bonusNumber) {
        validate(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validate(Lotto winningLotto, LottoNumber bonusNumber) {
        if (winningLotto.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public int matchCount(Lotto lotto) {
        return (int) lotto.toList().stream()
                .filter(num -> winningLotto.toList().contains(num))
                .count();
    }

    public boolean hasBonus(Lotto lotto) {
        return lotto.contains(bonusNumber);
    }
}
