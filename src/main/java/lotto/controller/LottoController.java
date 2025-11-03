package lotto.controller;

import java.math.BigDecimal;
import java.util.List;
import lotto.domain.lotto.Lotto;
import lotto.domain.ticket.LottoTicket;
import lotto.domain.winning.WinningLotto;
import lotto.dto.LottoInfo;
import lotto.dto.LottoResultInfo;
import lotto.facade.LottoFacadeService;

public class LottoController {
    private final LottoFacadeService lottoFacadeService;

    public LottoController(LottoFacadeService lottoFacadeService) {
        this.lottoFacadeService = lottoFacadeService;
    }

    public List<LottoInfo> generateLotto(LottoTicket lottoTicket) {
        return lottoFacadeService.purchaseLotto(lottoTicket);
    }

    public Lotto generateWinningLottoNumbers(List<Integer> numbers) {
        return lottoFacadeService.generateWinningLottoNumbers(numbers);
    }

    public WinningLotto generateWinningLotto(Lotto lotto, int bonusNumber) {
        return lottoFacadeService.generateWinningLotto(lotto, bonusNumber);
    }

    public List<LottoResultInfo> matchLottoRank(List<LottoInfo> userLotto, WinningLotto winningLotto) {
        return lottoFacadeService.figureLottoResult(userLotto, winningLotto);
    }

    public BigDecimal calculateReturns(List<LottoResultInfo> lottoResult, LottoTicket lottoTicket) {
        return lottoFacadeService.calculateReturns(lottoResult, lottoTicket);
    }
}
