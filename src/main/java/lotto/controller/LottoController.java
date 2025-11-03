package lotto.controller;

import lotto.domain.ticket.LottoTicket;
import lotto.facade.LottoFacadeService;

public class LottoController {
    private final LottoFacadeService lottoFacadeService;

    public LottoController(LottoFacadeService lottoFacadeService) {
        this.lottoFacadeService = lottoFacadeService;
    }

    public void generateLotto(int cash) {
        LottoTicket lottoTicket = new LottoTicket(cash);
    }

}
