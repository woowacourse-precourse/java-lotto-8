package lotto.service;

import java.util.ArrayList;
import java.util.List;
import lotto.constants.LottoConstants;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;

public class LottoResultService {
    public LottoResult calculateLottoResult(LottoTickets lottoTickets, WinningLotto winningLotto) {
        List<Rank> ranks = calculateRanks(lottoTickets, winningLotto);
        int purchaseAmount = calculatePurchaseAmount(lottoTickets);
        return new LottoResult(ranks, purchaseAmount);
    }

    private List<Rank> calculateRanks(LottoTickets lottoTickets, WinningLotto winningLotto) {
        List<Rank> ranks = new ArrayList<>();
        for (Lotto lotto : lottoTickets.getLottoTickets()) {
            Rank rank = matchLotto(lotto, winningLotto);
            ranks.add(rank);
        }
        return ranks;
    }

    private Rank matchLotto(Lotto lotto, WinningLotto winningLotto) {
        int matchCount = lotto.countMatchingNumbers(winningLotto.getWinningLotto());
        boolean hasBonus = lotto.containsNumber(winningLotto.getBonusNumber().getNumber());
        return Rank.getRankByMatchCount(matchCount, hasBonus);
    }

    private int calculatePurchaseAmount(LottoTickets lottoTickets) {
        return lottoTickets.getLottoTickets().size() * LottoConstants.LOTTO_PRICE;
    }
}
