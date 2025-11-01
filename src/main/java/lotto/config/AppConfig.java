package lotto.config;

import lotto.Lotto;
import lotto.controller.LottoController;
import lotto.service.LottoService;
import lotto.service.WinningResult;
import lotto.view.*;

import java.util.List;

public class AppConfig {

    private static LottoController lottoController;

    public AppConfig(List<Integer> numbers) {

        Lotto lotto = new Lotto(numbers);
        WinningResult winningResult = new WinningResult();
        LottoService lottoService = new LottoService(lotto, winningResult);
        lottoController = new LottoController(lottoService);

    }

    public static LottoController getLottoController() {
        return lottoController;
    }

    public static Input retry(Input input) {
        return new RetryProxyInput(input);
    }

    public static Input purchaseAmount() {
        return retry(new PurchaseAmountInput());
    }

    public static Input bonusNumber() {
        return retry(new BonusNumberInput());
    }

    public static Input winningNumber() {
        return retry(new WinningNumbersInput());
    }
}
