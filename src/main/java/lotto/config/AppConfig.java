package lotto.config;

import lotto.controller.LottoController;
import lotto.domain.LottoService;
import lotto.domain.LottoShop;
import lotto.domain.WinningResult;
import lotto.view.input.*;

public class AppConfig {

    private LottoController lottoController;

    public AppConfig() {
        WinningResult winningResult = new WinningResult();
        LottoService lottoService = new LottoService(winningResult);
        LottoShop lottoShop = new LottoShop(lottoService);
        lottoController = new LottoController(lottoService, lottoShop);

    }

    public LottoController getLottoController() {
        return lottoController;
    }

    public static Input retry(Input input) {
        return new RetryProxyInput(input);
    }

    public static Input getPurchaseAmountInput() {
        return retry(new PurchaseAmountInput());
    }

    public static Input getBonusNumberInput() {
        return retry(new BonusNumberInput());
    }

    public static Input getWinningNumberInput() {
        return retry(new WinningNumbersInput());
    }
}
