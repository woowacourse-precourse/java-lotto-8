package lotto.facade;

import java.util.List;
import lotto.domain.bounsball.BonusBall;
import lotto.domain.lotto.Lotto;
import lotto.domain.factory.LottoFactory;
import lotto.domain.rank.LottoRank;
import lotto.domain.ticket.LottoTicket;
import lotto.domain.winning.WinningLotto;
import lotto.domain.winning.WinningLottoService;
import lotto.dto.LottoInfo;

public class LottoFacadeService {
    private final WinningLottoService winningLottoService;
    private final LottoFactory lottoFactory;
    private List<Lotto> purchasedLotto;
    private WinningLotto winningLotto;

    public LottoFacadeService(WinningLottoService winningLottoService, LottoFactory lottoFactory) {
        this.winningLottoService = winningLottoService;
        this.lottoFactory = lottoFactory;
    }

    public List<LottoInfo> purchaseLotto(LottoTicket lottoTicket) {
        this.purchasedLotto = lottoFactory.generateLotto(lottoTicket);
        return LottoInfo.from(purchasedLotto);
    }

    public void generateWinningLotto(List<Integer> numbers, int bonusNumber) {
        Lotto lotto = lottoFactory.generateWinningLotto(numbers);
        BonusBall bonusBall = new BonusBall(bonusNumber);

        this.winningLotto = new WinningLotto(lotto, bonusBall);
    }

}
