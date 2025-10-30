package lotto.controller;

import lotto.Lotto;
import lotto.io.LottoInputProcessor;
import lotto.io.LottoOutputProcessor;
import lotto.service.LottoService;

import java.util.List;
import java.util.Set;

public class LottoController {

    private final LottoService lottoService;
    private final LottoInputProcessor lottoInputProcessor;
    private final LottoOutputProcessor lottoOutputProcessor;

    public LottoController(LottoService lottoService, LottoInputProcessor lottoInputProcessor, LottoOutputProcessor lottoOutputProcessor) {
        this.lottoService = lottoService;
        this.lottoInputProcessor = lottoInputProcessor;
        this.lottoOutputProcessor = lottoOutputProcessor;
    }

    public void execute(){
        lottoOutputProcessor.printMessage("구입금액을 입력해 주세요.");
        int paymentAmount = lottoInputProcessor.processPayment();
        int purchaseAmount = paymentAmount / 1000;

        List<Lotto> lottos = lottoService.initializeLottos(purchaseAmount);

        lottoOutputProcessor.printLottos(lottos);
        lottoOutputProcessor.printMessage(purchaseAmount+"개를 구매했습니다.\n");

        lottoOutputProcessor.printMessage("당첨 번호를 입력해 주세요.");
        Set<Integer> myLottoNumbers = lottoInputProcessor.processUserLottoNumbers();

        lottoOutputProcessor.printMessage("보너스 번호를 입력해 주세요.");
        int bonusNumber = lottoInputProcessor.processBonusNumber();
    }

}
