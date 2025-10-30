package lotto.application.service;

import lotto.application.port.inbound.WinningLottoUseCase;
import lotto.application.port.outbound.Provider;
import lotto.domain.lotto.BonusNumber;
import lotto.domain.lotto.WinningLotto;

import java.util.List;

public class WinningLottoService implements WinningLottoUseCase {
    private final Provider<WinningLotto> provider;

    public WinningLottoService(Provider<WinningLotto> provider) {
        this.provider = provider;
    }

    @Override
    public void registerWinningLotto(List<Integer> numbers) {
        provider.save(WinningLotto.of(numbers));
    }

    @Override
    public void registerBonusNumber(int bonusNumberValue) {
        WinningLotto winningLotto = getWinningLotto();
        BonusNumber bonusNumber = new BonusNumber(bonusNumberValue);
        provider.save(winningLotto.with(bonusNumber));
    }
    @Override
    public WinningLotto getWinningLotto() {
        return provider.get();
    }
}
