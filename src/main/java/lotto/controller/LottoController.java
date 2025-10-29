package lotto.controller;

import java.util.List;

import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

/*
 * 전체 실행 흐름 제어.
 * 1) 금액 안내 출력 → 2) 금액 입력/검증 → 3) N장 발행 → 4) 목록 출력
 * 금액이 잘못되면 [ERROR] 출력 후 즉시 종료한다.
 */
public class LottoController {
    private final InputView in = new InputView();
    private final OutputView out = new OutputView();
    private final LottoService service = new LottoService();
    private final LottoMachine machine = new LottoMachine();

    public void run() {
        try {
            out.purchaseAmount();
            long amount = in.purchaseAmount();
            int count = service.purchaseCount(amount);

            out.buyCount(count);
            List<Lotto> tickets = machine.issueMany(count);
            out.ticketsNum(tickets);

        } catch (IllegalArgumentException e) {
            out.printError(e.getMessage());
            // 예외 발생 시 프로그램 종료
            return;
        }
    }
}
