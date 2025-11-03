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
    private LottoGenerator generator = new LottoGenerator();

    public void run() {
        // 1. 구입 금액 입력
        String rawAmount = inputView.readPurchaseAmount();
        int amount = InputParser.parseToInt(rawAmount);
        Money money = Money.from(amount);

        // 2. 장수 계산
        int count = money.calculateTicketCount();

        // 3. 로또 발행
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            tickets.add(generator.generate());
        }
        // 4. 발행 티켓 출력
        outputView.printPurchaseCount(count);
        outputView.printLottos(tickets);

        // 5. 당첨 번호/보너스 입력
        WinningNumbers winningNumbers = readValidWinningNumbers();

        // 6. 등수별 결과 집계
        Map<Rank, Integer> result = calculateResults(tickets, winningNumbers);

        // 7. 통계 출력
        outputView.printStatistics(result);
    }

    private WinningNumbers readValidWinningNumbers() {
        while (true) {
            try {
                String rawWinning = inputView.readWinningNumbers();
                String rawBonus = inputView.readBonusNumber();

                return new WinningNumbers(
                        InputParser.parseCsvToInts(rawWinning),
                        InputParser.parseToInt(rawBonus)
                );
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private Map<Rank, Integer> calculateResults(List<Lotto> tickets, WinningNumbers winning) {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);

        for (Lotto ticket : tickets) {
            Rank rank = Judge.judge(ticket, winning);

            Integer count = result.get(rank);
            if (count == null) {
                count = 0;
            }
            result.put(rank, count + 1);
        }

        return result;
    }
}
