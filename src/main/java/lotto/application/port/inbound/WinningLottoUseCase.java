package lotto.application.port.inbound;

import lotto.domain.lotto.WinningLotto;

import java.util.List;

public interface WinningLottoUseCase {

    void registerWinningLotto(List<Integer> numbers);

    void registerBonusNumber(int bonusNumberValue);

    WinningLotto getWinningLotto();
}
