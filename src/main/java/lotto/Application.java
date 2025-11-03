package lotto;

import lotto.Service.LottoMachine;
import lotto.Service.LottoStore;
import lotto.View.InputView;
import lotto.View.OutputView;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        try {
            InputView inputView = new InputView();
            OutputView outputView = new OutputView();

            LottoMachine lottoMachine = new LottoMachine();
            LottoStore lottoStore = new LottoStore(lottoMachine);

            int amount = inputView.inputPurchaseAmount();
            List<Lotto> lottos = lottoStore.buyLottos(amount);
            outputView.printLottos(lottos);

            List<Integer> winningNumbers = inputView.inputWinningNumber();
            int bonusNumber = inputView.inputBonusNumber(winningNumbers);

            LottoResult lotto = LottoResult.of(lottos, winningNumbers, bonusNumber);
            outputView.printResult(lotto);
        } catch(IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }
}
