package lotto.facade;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.List;
import lotto.domain.bounsball.BonusBall;
import lotto.domain.lotto.Lotto;
import lotto.domain.factory.LottoFactory;
import lotto.domain.rank.LottoRank;
import lotto.domain.ticket.LottoTicket;
import lotto.domain.winning.WinningLotto;
import lotto.domain.winning.WinningLottoCalculator;
import lotto.dto.LottoInfo;
import lotto.dto.LottoResultInfo;

public class LottoFacadeService {
    private final WinningLottoCalculator winningLottoCalculator;
    private final LottoFactory lottoFactory;

    public LottoFacadeService(WinningLottoCalculator winningLottoCalculator, LottoFactory lottoFactory) {
        this.winningLottoCalculator = winningLottoCalculator;
        this.lottoFactory = lottoFactory;
    }

    public List<LottoInfo> purchaseLotto(LottoTicket lottoTicket) {
        List<Lotto> purchasedLotto = lottoFactory.generateLotto(lottoTicket);
        return LottoInfo.from(purchasedLotto);
    }

    public Lotto generateWinningLottoNumbers(List<Integer> numbers) {
        return lottoFactory.generateWinningLotto(numbers);
    }

    public WinningLotto generateWinningLotto(Lotto lotto, int bonusNumber) {
        BonusBall bonusBall = new BonusBall(bonusNumber);
        return new WinningLotto(lotto, bonusBall);
    }

    public List<LottoResultInfo> figureLottoResult(List<LottoInfo> userLotto, WinningLotto winningLotto) {
        EnumMap<LottoRank, Integer> lottoRanks = winningLottoCalculator.matchLottoRank(userLotto, winningLotto);
        return winningLottoCalculator.organizeLottoResult(lottoRanks);
    }

    public BigDecimal calculateReturns(List<LottoResultInfo> lottoResult, LottoTicket lottoTicket) {
        return winningLottoCalculator.calculateReturns(lottoResult, lottoTicket);
    }


}
