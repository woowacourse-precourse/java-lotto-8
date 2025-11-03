package lotto;

import java.util.List; // import
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoService lottoService = new LottoService();

        // 1. 로또 구매
        int purchaseAmount = inputView.readPurchaseAmount();
        int lottoCount = lottoService.calculateLottoCount(purchaseAmount);
        outputView.printLottoCount(lottoCount);

        // 2. 로또 발급 및 출력
        List<Lotto> lottos = lottoService.generateLottos(lottoCount);
        outputView.printLottos(lottos);
    }
}