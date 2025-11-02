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
        long amount = readPurchaseAmount(); // 재입력 포함
        out.purchaseAmount();
        int count = service.purchaseCount(amount);

        // 2) 로또 발행 및 구매 결과 출력
        out.buyCount(count);
        List<Lotto> tickets = machine.issueMany(count);
        out.ticketsNum(tickets);

        // 3) 당첨/보너스 입력
        List<Integer> winning = readWinning();
        int bonus = readBonus(winning);

        // 4) 통계 계산 및 출력
        var counts = service.tallyRanks(tickets, winning, bonus);
        long prize = service.totalPrize(counts);
        String yield = service.yieldPercent(prize, amount);

        out.statistics(counts, yield);
    }

    // 금액 입력 — 잘못된 경우 [ERROR] 출력 후 재입력 반복
    private long readPurchaseAmount() {
        while (true) {
            try {
                out.purchaseAmount();
                long amount = in.purchaseAmount();
                service.purchaseCount(amount); // 검증
                return amount;
            } catch (IllegalArgumentException e) {
                out.printError(e.getMessage());
            }
        }
    }

    // 당첨 번호 입력 — 예외 발생 시 재입력
    private List<Integer> readWinning() {
        while (true) {
            try {
                return in.winningNums();
            } catch (IllegalArgumentException e) {
                out.printError(e.getMessage());
            }
        }
    }

    // 보너스 번호 입력 — 예외 발생 시 재입력
    private int readBonus(List<Integer> winning) {
        while (true) {
            try {
                return in.bonusNumber(winning);
            } catch (IllegalArgumentException e) {
                out.printError(e.getMessage());
            }
        }
    }
}
