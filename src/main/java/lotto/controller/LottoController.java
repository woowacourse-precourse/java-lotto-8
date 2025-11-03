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
        List<Lotto> lottos = buyLottoByMoney();

        lottoConsole.showBoughtLotto(lottos);

        LottoResultResponseDto resultDto = getResultStatus(lottos);

        lottoConsole.getResultStatus(resultDto);
    }

    private List<Lotto> buyLottoByMoney() {
        try {
            int money = lottoConsole.moneyInputFlow();

            if (money % LOTTO_FEE != 0) {
                throw new IllegalArgumentException("[ERROR] 로또는 1000원 단위로만 구매할 수 있습니다.");
            }

            int amount = money / LOTTO_FEE;

            return lottoFactory.printLotto(amount);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] 금액은 1,000 단위여야 합니다.");
            return buyLottoByMoney();
        }
    }

    private LottoResultResponseDto getResultStatus(List<Lotto> lottos) {
        try {
            return winnerChecker
                    .getResultStatus(
                            lottos,
                            Lotto.of(lottoConsole.lottoInputFlow()),
                            lottoConsole.bonusInputFlow()
                    );
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            return getResultStatus(lottos);
        }
    }
}
