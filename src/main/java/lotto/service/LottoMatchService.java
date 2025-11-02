package lotto.service;

import lotto.Lotto;
import lotto.Rank;
import lotto.WinningTicket;

import java.util.List;
import java.util.Map;

public interface LottoMatchService {
    Map<Rank, Integer> matchAll(List<Lotto> lottos, WinningTicket winningTicket);
    Rank match(Lotto lotto, WinningTicket winningTicket);
}