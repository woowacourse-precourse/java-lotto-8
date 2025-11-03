package lotto.controller;

import lotto.strategy.WinnerChecker;
import lotto.console.LottoConsole;
import lotto.domain.Lotto;
import lotto.dto.LottoResultResponseDto;
import lotto.factory.AutoLottoFactory;
import lotto.factory.LottoFactory;

import java.util.List;

public class LottoController {
    private static final int LOTTO_FEE = 1000;
    private final LottoFactory lottoFactory;
    private final LottoConsole lottoConsole;
    private final WinnerChecker winnerChecker;

    public LottoController(
            // 주입이 한가지 이므로 일단 자동 주입
    ) {
        this.lottoFactory = new AutoLottoFactory();
        this.lottoConsole = new LottoConsole();
        this.winnerChecker = new WinnerChecker();
    }

    public void run() {
        List<Lotto> lottos = buyLottoByMoney(lottoConsole.moneyInputFlow());

        lottoConsole.showBoughtLotto(lottos);

        LottoResultResponseDto resultDto = winnerChecker
                .getResultStatus(
                        lottos,
                        Lotto.of(lottoConsole.lottoInputFlow()),
                        lottoConsole.bonusInputFlow()
                );

        lottoConsole.getResultStatus(resultDto);
    }

    private List<Lotto> buyLottoByMoney(int money) {
        int amount = money / LOTTO_FEE;

        return lottoFactory.printLotto(amount);
    }
}
