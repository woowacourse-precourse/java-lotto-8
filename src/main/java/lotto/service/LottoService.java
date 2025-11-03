package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.Money;
import lotto.domain.WinningNumbers;

import java.util.List;

public interface LottoService {
    List<Lotto> issueTickets(Money money);
    Result judge(List<Lotto> tickets, WinningNumbers winning);
    double yieldRate(Result result, Money money);
}