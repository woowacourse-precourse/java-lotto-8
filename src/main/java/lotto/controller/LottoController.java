package lotto.controller;

import lotto.domain.*;
import lotto.util.InputParser;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.EnumMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoGenerator generator = new LottoGenerator();

    public void run() {
        // 1) 구입 금액 입력
        Money money = readValidMoney();

        // 2) 장수 계산
        int count = money.calculateTicketCount();

        // 3) 로또 발행
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            tickets.add(generator.generate());
        }

        // 4) 발행 티켓 출력
        outputView.printPurchaseCount(count);
        outputView.printLottos(tickets);

        // 5) 당첨 번호/보너스 입력
        List<Integer> main = readValidWinningMain();
        int bonus = readValidBonus(main);
        WinningNumbers winningNumbers = new WinningNumbers(main, bonus);

        // 6) 등수별 결과 집계
        Map<Rank, Integer> result = calculateResults(tickets, winningNumbers);

        // 7) 통계/수익률 출력
        outputView.printStatistics(result);
        double profitRate = calculateProfitRate(result, money);
        outputView.printProfitRate(profitRate);
    }

    // --- 입력/검증 루프들 ---

    private Money readValidMoney() {
        while (true) {
            try {
                String rawAmount = inputView.readPurchaseAmount();
                int amount = InputParser.parseToInt(rawAmount);
                return Money.from(amount);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private List<Integer> readValidWinningMain() {
        while (true) {
            try {
                String rawWinning = inputView.readWinningNumbers();
                List<Integer> parsed = InputParser.parseCsvToInts(rawWinning);
                WinningNumbers.validateMain(parsed); // 메인만 검증
                return parsed;
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private int readValidBonus(List<Integer> main) {
        while (true) {
            try {
                String rawBonus = inputView.readBonusNumber();
                int bonus = InputParser.parseToInt(rawBonus);
                WinningNumbers.validateBonus(bonus, main); // 보너스만 검증
                return bonus;
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    // --- 계산/출력 보조 ---

    private Map<Rank, Integer> calculateResults(List<Lotto> tickets, WinningNumbers winning) {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Lotto ticket : tickets) {
            Rank rank = Judge.judge(ticket, winning);
            result.merge(rank, 1, Integer::sum);
        }
        return result;
    }

    private double calculateProfitRate(Map<Rank, Integer> counts, Money money) {
        long totalPrize = 0L;
        for (Map.Entry<Rank, Integer> e : counts.entrySet()) {
            totalPrize += (long) e.getKey().prize() * e.getValue();
        }
        return (totalPrize * 100.0) / money.totalAmount();
    }
}
