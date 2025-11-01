package lotto;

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
        int lottoCount = money / 1000;
        outputView.printLottoCount(lottoCount);

        List<Lotto> lottos = LottoGenerator.createLottos(lottoCount);
        outputView.printLottos(lottos);

        Lotto answer = inputView.readWinningNumbers();

        int bonus = inputView.readBonusNumber(answer);

        lottoService.evaluateResults(lottos, answer, bonus);
        outputView.printStatisticHeader();
        outputView.printResult(Counter.getInstance());
        outputView.printYield(lottoService.getTotalPrize(), money);
    }
}
