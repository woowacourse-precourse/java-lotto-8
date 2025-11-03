package lotto;

import java.util.List;
import lotto.domain.LottoResult; // import
import lotto.domain.WinningLotto;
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

        // 3. 당첨 번호 및 보너스 번호 입력
        Lotto winningNumbers = inputView.readWinningLotto();
        int bonusNumber = inputView.readBonusNumber(winningNumbers);
        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        // 4. 당첨 통계 계산
        LottoResult result = lottoService.calculateStatistics(lottos, winningLotto);
        double profitRate = lottoService.calculateProfitRate(
                result.calculateTotalPrize(),
                purchaseAmount
        );

        // 5. 결과 출력
        outputView.printStatistics(result);
        outputView.printProfitRate(profitRate);
    }
}