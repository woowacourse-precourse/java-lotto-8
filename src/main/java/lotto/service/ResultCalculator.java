package lotto.service;

import lotto.domain.*;
public class ResultCalculator {
    public ResultSummary summarize(LottoBundle bundle, WinningNumbers winning) {
        ResultSummary sum = new ResultSummary();
        for (LottoTicket t : bundle.tickets()) sum.add(judge(t.lotto(), winning));
        return sum;
    }


    private Rank judge(Lotto lotto, WinningNumbers winning) {
        long matches = lotto.countMatch(winning.mains());
        boolean bonus = matches == 5 && lotto.contains(winning.bonus());
        return Rank.of(matches, bonus);
    }
}
