package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoCheckHistory;
import lotto.dto.LottoWinningNumber;
import lotto.dto.PurchaseHistory;
import lotto.view.OutputView;
import lotto.service.LottoService;

import java.util.ArrayList;
import java.util.List;

public class LottoController {
    private final LottoService lottoService;

    public LottoController(){
        this(new LottoService());
    }

    public LottoController(LottoService lottoService){
        this.lottoService = lottoService;
    }

    public PurchaseHistory purchase(int amount){
        int lottoCount = lottoService.getLottoCountForAmount(amount);
        List<Lotto> lottoList = new ArrayList<>();

        for(int i=0;i<lottoCount;++i){
            lottoList.add(lottoService.generate());
        }
        OutputView.printLottoPurchaseHistory(lottoList);
        return new PurchaseHistory(amount, lottoList);
    }

    public void check(PurchaseHistory purchaseHistory, LottoWinningNumber winningNumber){
        LottoCheckHistory checkHistory = lottoService.check(purchaseHistory.lottoList(), winningNumber);

        OutputView.printTotalStatus(purchaseHistory, checkHistory);
    }
}
