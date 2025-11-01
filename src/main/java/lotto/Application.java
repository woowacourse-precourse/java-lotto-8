package lotto;

import lotto.domain.WinningLotto;
import lotto.domain.LottoConfig;
import lotto.domain.Counter;
import lotto.domain.LottoService;
import lotto.utils.LottoGenerator;
import lotto.views.InputView;
import lotto.views.OutputView;

import java.util.*;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoService lottoService = new LottoService();

        int money = inputView.readMoney();
        int lottoCount = money / LottoConfig.LOTTO_PRICE;
        outputView.printLottoCount(lottoCount);

        List<Lotto> lottos = LottoGenerator.createLottos(lottoCount);
        outputView.printLottos(lottos);

        Lotto winningNumbers = inputView.readWinningNumbers();
        WinningLotto winningLotto = createWinningLotto(inputView, winningNumbers);

        int totalPrize = lottoService.evaluateResults(lottos, winningLotto);
        outputView.printStatisticHeader();
        outputView.printResult(Counter.getInstance());
        outputView.printYield(totalPrize, money);
    }

    private static WinningLotto createWinningLotto(InputView inputView, Lotto winningNumbers) {
        while (true) {
            try {
                int bonusNumber = inputView.readBonusNumber();
                return new WinningLotto(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
