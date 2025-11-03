package lotto.controller;

import lotto.domain.WinningNumbers;
import lotto.dto.LottoResult;
import lotto.dto.Lottos;
import lotto.service.LottoService;
import lotto.view.LottoView;

public class LottoController {

    private final LottoView lottoView;
    private final LottoService lottoService;

    public LottoController(LottoView lottoView, LottoService lottoService) {
        this.lottoView = lottoView;
        this.lottoService = lottoService;
    }

    public void run(){
        int amount = lottoView.getAmount();
        Lottos lottos = lottoService.issueLottos(amount);
        lottoView.renderLottos(lottos);
        WinningNumbers winningNumbers = lottoView.getWinningNumbers();
        LottoResult lottoResult = lottoService.getLottoResult(lottos, winningNumbers);
        lottoView.renderLottoResult(lottoResult, amount);
    }

}
