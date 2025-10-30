package lotto.infrastructure.provider;

import lotto.application.port.outbound.Provider;
import lotto.domain.lotto.WinningLotto;

public class WinningLottoProvider implements Provider<WinningLotto> {
    private WinningLotto winningLotto;
    public void save(WinningLotto winningLotto) {
        this.winningLotto = winningLotto;
    }
    public WinningLotto get() {
        return winningLotto;
    }
}
