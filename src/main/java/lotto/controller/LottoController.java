package lotto.controller;

import java.util.List;
import lotto.domain.rank.LottoRank;
import lotto.domain.ticket.LottoTicket;
import lotto.dto.LottoInfo;
import lotto.facade.LottoFacadeService;

public class LottoController {
    private final LottoFacadeService lottoFacadeService;

    public LottoController(LottoFacadeService lottoFacadeService) {
        this.lottoFacadeService = lottoFacadeService;
    }

    public List<LottoInfo> generateLotto(int cash) {
        LottoTicket lottoTicket = new LottoTicket(cash);
        return lottoFacadeService.purchaseLotto(lottoTicket);
    }

    public void generateWinningLotto(List<Integer> numbers, int bonusNumber) {
        lottoFacadeService.generateWinningLotto(numbers, bonusNumber);
    }

}
