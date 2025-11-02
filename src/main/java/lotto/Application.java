package lotto;

import lotto.Service.LottoMachine;
import lotto.Service.LottoStore;
import lotto.View.InputView;
import lotto.View.OutputView;
import lotto.domain.Lotto;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        LottoMachine lottoMachine = new LottoMachine();
        LottoStore lottoStore = new LottoStore(lottoMachine);

        int amount = inputView.inputPurchaseAmount();
        List<Lotto> Lottos = lottoStore.buyLottos(amount);
        outputView.printLottos(Lottos);

    }
}
