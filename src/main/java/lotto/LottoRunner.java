package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.WinningLotto;
import lotto.dto.LottoResult;
import lotto.service.LottoCalculateService;
import lotto.service.LottoGenerateService;
import lotto.service.LottoPurchaseService;
import lotto.utils.ExecutionUtils;

import java.util.List;

public class LottoRunner {
    private final LottoGenerateService lottoGenerateService = new LottoGenerateService();
    private final LottoPurchaseService lottoPurchaseService = new LottoPurchaseService(lottoGenerateService);
    private final LottoCalculateService lottoCalculateService = new LottoCalculateService();

    public void run() {
        List<Lotto> lottos = purchaseLotto();
        ConsoleWriter.printPurchasedLottos(lottos);
        WinningLotto winningLotto = readWinningLotto();
        BonusNumber bonusNumber = readBonusNumber(winningLotto);
        Console.close();
        LottoResult result = lottoCalculateService.summingLottoResult(lottos, winningLotto, bonusNumber);
        ConsoleWriter.printLottoResult(result);
    }

    private List<Lotto> purchaseLotto() {
        return ExecutionUtils.retryIfArgumentExceptionOccurred(() -> {
            ConsoleWriter.askInputMoney();
            String budgetText = Console.readLine();
            int budget = InputParser.parsePurchaseAmount(budgetText);
            return lottoPurchaseService.purchase(budget);
        });
    }

    private WinningLotto readWinningLotto() {
        return ExecutionUtils.retryIfArgumentExceptionOccurred(() -> {
            ConsoleWriter.askWinningNumber();
            String winningNumberText = Console.readLine();
            return new WinningLotto(InputParser.parseWinningNumber(winningNumberText));
        });
    }

    private BonusNumber readBonusNumber(WinningLotto winningLotto) {
        return ExecutionUtils.retryIfArgumentExceptionOccurred(() -> {
            ConsoleWriter.askBonusNumber();
            String bonusNumberText = Console.readLine();
            return new BonusNumber(InputParser.parseBonusNumber(bonusNumberText), winningLotto);
        });
    }
}
