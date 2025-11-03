package lotto.controller;

import lotto.Lotto;
import lotto.constant.LottoConstants;
import lotto.constant.Message;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoStatistics;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class LottoGameController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoGenerator lottoGenerator;

    public LottoGameController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoGenerator = new LottoGenerator();
    }

    public void run() {
        int purchaseAmount = readPurchaseAmountWithRetry();
        LottoTickets tickets = purchaseLottoTickets(purchaseAmount);
        outputView.printPurchaseResult(tickets);

        WinningLotto winningLotto = readWinningLottoWithRetry();
        List<Rank> ranks = tickets.match(winningLotto);

        LottoStatistics statistics = new LottoStatistics(ranks, purchaseAmount);
        outputView.printStatistics(statistics);
    }

    private int readPurchaseAmountWithRetry() {
        outputView.printInputPrompt(Message.INPUT_PURCHASE_AMOUNT);
        return retryOnException(() -> {
            int amount = inputView.readPurchaseAmount();
            validatePurchaseAmount(amount);
            return amount;
        });
    }

    private void validatePurchaseAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(Message.ERROR_INVALID_PURCHASE_AMOUNT_POSITIVE);
        }
        if (amount % LottoConstants.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(Message.ERROR_INVALID_PURCHASE_AMOUNT_UNIT);
        }
    }

    private LottoTickets purchaseLottoTickets(int purchaseAmount) {
        int count = purchaseAmount / LottoConstants.LOTTO_PRICE;
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(lottoGenerator.generate());
        }
        return new LottoTickets(lottos);
    }

    private WinningLotto readWinningLottoWithRetry() {
        Lotto winningNumbers = readWinningNumbersWithRetry();
        outputView.printInputPrompt(Message.INPUT_BONUS_NUMBER);
        return retryOnException(() -> {
            int bonusNumber = inputView.readBonusNumber();
            return new WinningLotto(winningNumbers, bonusNumber);
        });
    }

    private Lotto readWinningNumbersWithRetry() {
        outputView.printInputPrompt(Message.INPUT_WINNING_NUMBERS);
        return retryOnException(() -> {
            List<Integer> numbers = inputView.readWinningNumbers();
            return new Lotto(numbers);
        });
    }

    private <T> T retryOnException(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }
}
