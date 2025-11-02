package lotto.controller;

import java.util.List;

import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

/*
 * 전체 실행 흐름 제어: 입력 → 발행/출력 → 당첨입력 → 통계/수익률 출력
 */
public class LottoController {
    private final InputView in = new InputView();
    private final OutputView out = new OutputView();
    private final LottoService service = new LottoService();
    private final LottoMachine machine = new LottoMachine();

    public void run() {
        // 1) 구입 금액 입력 및 장수 계산
        out.purchaseAmount();
        long amount = in.purchaseAmount();
        int count = service.purchaseCount(amount);

        // 2) 로또 발행 및 구매 결과 출력
        out.buyCount(count);
        List<Lotto> tickets = machine.issueMany(count);
        out.ticketsNum(tickets);

        // 3) 당첨/보너스 입력
        List<Integer> winning = in.winningNums();
        int bonus = in.bonusNumber(winning);

        // 4) 통계 계산 및 출력
        var counts = service.tallyRanks(tickets, winning, bonus);
        long prize = service.totalPrize(counts);
        String yield = service.yieldPercent(prize, amount);
        out.statistics(counts, yield);
    }
}
