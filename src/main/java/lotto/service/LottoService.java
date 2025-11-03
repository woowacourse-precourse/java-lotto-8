package lotto.service;

import lotto.model.LottoResult;
import lotto.model.LottoTickets;
import lotto.model.Money;
import lotto.model.WinningLotto;

public interface LottoService {
    LottoTickets purchaseTickets(Money money);
    LottoResult evaluate(LottoTickets tickets, WinningLotto winning);
    double calculateProfitRate(LottoResult result, Money money);
}
