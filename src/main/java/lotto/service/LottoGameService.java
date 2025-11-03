package lotto.service;

import java.util.List;
import lotto.model.Lotto;
import lotto.model.LottoResult;
import lotto.model.WinningNumbers;

public interface LottoGameService {
    List<Lotto> buyLottoTicket(final Long amount);

    WinningNumbers generateWinningNumbers(final String winningInput, final String bonusInput);

    LottoResult checkLottoTickets(final List<Lotto> lottoTickets, final WinningNumbers winningNumbers);

    double calculateRateOfReturn(final Long amount, final Long totalPrize);
}