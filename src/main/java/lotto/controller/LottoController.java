package lotto.controller;

import lotto.Error.Error;
import lotto.model.Lotto;
import lotto.model.LottoMatch;
import lotto.model.LottoRank;
import lotto.model.LottoResult;
import lotto.service.LottoService;
import lotto.validator.InputValidator;
import lotto.view.Input;
import lotto.view.Output;

import java.util.List;
import java.util.Map;

public class LottoController {
    private final LottoService lottoService;

    public LottoController(LottoService lottoService) {
        this.lottoService = lottoService;
    }

    public void run() {
        try {
            int amount = validateAmount();
            List<Lotto> lottos = purchaseLottos(amount);
            LottoResult result = createLottoResult(lottos);

            Output.printResult(result.removeNone(), result.revenue(amount));
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            throw e;
        }
    }

    private LottoResult createLottoResult(List<Lotto> lottos) {
        Map<LottoRank, Integer> result = matches().getLottoResult((lottos));
        return new LottoResult(result);
    }

    private LottoMatch matches() {
        List<Integer> winNumbers = validateWinNumbers();
        int bonus = validateBonus();
        Lotto winningLotto = lottoService.createLotto(winNumbers, bonus);
        return new LottoMatch(winningLotto, bonus);
    }

    private List<Lotto> purchaseLottos(int amount) {
        List<Lotto> lottos = lottoService.createLottos(amount);
        Output.printLotto(lottos, lottoService.getQuantity(amount));

        return lottos;
    }

    private int validateAmount() {
        return InputValidator.of(Input.readAmount())
                             .checkEmpty()
                             .checkNumeric(Error.INVALID_AMOUNT_NUMERIC.getMessage())
                             .asInt();
    }

    private List<Integer> validateWinNumbers() {
        return InputValidator.of(Input.readWinNumbers())
                             .checkEmpty()
                             .checkNumeric()
                             .asListInt();
    }

    private int validateBonus() {
        return InputValidator.of(Input.readBonus())
                             .checkEmpty()
                             .checkNumeric(Error.INVALID_BONUS_NUMERIC.getMessage())
                             .asInt();
    }
}
