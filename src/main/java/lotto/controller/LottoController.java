package lotto.controller;

import lotto.dto.PurchaseResult;
import lotto.model.Lotto;
import lotto.model.LottoMatch;
import lotto.model.LottoRank;
import lotto.model.LottoResult;
import lotto.service.LottoService;
import lotto.util.RetryExecutor;
import lotto.view.InputManager;
import lotto.view.Output;

import java.util.List;
import java.util.Map;

public class LottoController {
    private final InputManager inputManager;
    private final LottoService lottoService;

    public LottoController(InputManager inputManager,LottoService lottoService) {
        this.inputManager = inputManager;
        this.lottoService = lottoService;
    }

    public void run() {
        PurchaseResult purchase = RetryExecutor.run(this::purchaseLottos);
        LottoResult result = createLottoResult(purchase.lottos());

        Output.printResult(result.removeNone(), result.revenue(purchase.amount()));
    }

    private LottoResult createLottoResult(List<Lotto> lottos) {
        Map<LottoRank, Integer> result = matches().getLottoResult((lottos));
        return new LottoResult(result);
    }

    private LottoMatch matches() {
        Lotto winningLotto = getWinningLotto();
        int bonus = RetryExecutor.run(() -> {
            int num = inputManager.validateBonus();
            lottoService.validateBonus(winningLotto, num);
            return num;
        });
        return new LottoMatch(winningLotto, bonus);
    }

    private Lotto getWinningLotto() {
        List<Integer> winNumbers = RetryExecutor.run(()-> {
            List<Integer> numbers = inputManager.validateWinNumbers();
            lottoService.validateLotto(numbers);
            return numbers;
        });
        return lottoService.createLotto(winNumbers);
    }

    private PurchaseResult purchaseLottos() {
        int amount = inputManager.validateAmount();
        List<Lotto> lottos = lottoService.createLottos(amount);

        Output.printLotto(lottos, lottoService.getQuantity(amount));
        return new PurchaseResult(amount, lottos);
    }
}
