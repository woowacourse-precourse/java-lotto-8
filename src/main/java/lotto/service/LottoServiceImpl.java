package lotto.service;

import lotto.model.*;
import lotto.model.generator.LottoNumberGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class LottoServiceImpl implements LottoService {

    private final LottoNumberGenerator generator;

    public LottoServiceImpl(LottoNumberGenerator generator) {
        this.generator = generator;
    }

    // 로또 티켓 구매
    @Override
    public LottoTickets purchaseTickets(Money money) {
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < money.ticketCount(); i++) {
            tickets.add(new Lotto(generator.generate()));
        }
        return new LottoTickets(tickets);
    }

    // 당첨 결과 평가
    @Override
    public LottoResult evaluate(LottoTickets tickets, WinningLotto winning) {
        ResultEvaluator evaluator = new ResultEvaluator();
        return evaluator.evaluate(tickets, winning);
    }

    // 수익률 계산
    @Override
    public double calculateProfitRate(LottoResult result, Money money) {
        Map<LottoRank, Integer> counts = result.counts();
        Profit profit = Profit.of(counts, money.amount());
        return profit.ratePercent();
    }
}
