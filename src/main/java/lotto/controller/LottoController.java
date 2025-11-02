package lotto.controller;

import lotto.domain.*;
import lotto.util.InputParser;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.ArrayList;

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

        // 4. 출력
        outputView.printPurchaseCount(count);
        outputView.printLottos(tickets);
    }
}
