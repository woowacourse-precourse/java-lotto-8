package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.RandomLottoNumber;
import lotto.service.LottoService;
import lotto.validation.Validator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoController {
    private static final int PURCHASE_PER_LOTTO = 1000;

    private final Validator validator;
    private final LottoService lottoService;
    private final OutputView outputView;
    private final InputView inputView;

    public LottoController(Validator validator, LottoService lottoService,InputView inputView, OutputView outputView){
        this.validator = validator;
        this.lottoService = lottoService;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void start(){
        int ticketCount = getTicketCount();
        List<Lotto> lottos = lottoService.generateAutoLottoNumbers(ticketCount);
        outputView.printAutoLottoNumber(lottos, ticketCount);

        Lotto winningNumbers = getWinningNumbers();
        int bonusNumber = getBonusNumber(winningNumbers);

        Map<LottoRank, Integer> result = lottoService.calculateResult(lottos, winningNumbers, bonusNumber);
        outputView.printTotalWinningMessage(result);

        double profitRatio = lottoService.calculateProfitRatio(result, ticketCount * PURCHASE_PER_LOTTO);
        outputView.printProfitMessage(profitRatio);
    }

    private int getTicketCount(){
        String purchaseAmount = inputView.getPurchaseAmount();
        return validator.validatePurchaseAmount(purchaseAmount);
    }

    private Lotto getWinningNumbers(){
        String winningNumbers = inputView.getWinningNumbers();
        return validator.validateWinningNumbers(winningNumbers);
    }

    private int getBonusNumber(Lotto winningNumbers){
        String bonusNumber = inputView.getBonusNumber();
        return validator.compareBonusWithWinning(winningNumbers ,bonusNumber);
    }


}
