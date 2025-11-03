package lotto.controller;

import java.util.List;
import lotto.enums.LottoRank;
import lotto.enums.Message;
import lotto.model.Lotto;
import lotto.model.LottoResult;
import lotto.model.Wallet;
import lotto.model.WinningNumbers;
import lotto.service.LottoGameService;
import lotto.view.input.InputView;
import lotto.view.output.OutputView;

public class LottoGameController implements Controller {
    public static final String LINE_BREAK = "\n";
    private final LottoGameService service;
    private final InputView<String> inputView;
    private final OutputView<String> outputView;

    public LottoGameController(LottoGameService service, InputView<String> inputView, OutputView<String> outputView) {
        this.service = service;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    @Override
    public void run() {
        Wallet wallet = readPurchaseAmount();
        List<Lotto> tickets = purchaseTickets(wallet);
        WinningNumbers winningNumbers = readWinningNumbers();
        LottoResult result = checkResults(tickets, winningNumbers);
        displayResults(result, wallet);
    }

    private Wallet readPurchaseAmount() {
        try {
            outputView.print(Message.INIT.getValue());
            String input = inputView.read();
            return Wallet.of(input);
        } catch (IllegalArgumentException e) {
            outputView.print(e.getMessage());
            return readPurchaseAmount();
        }
    }

    private List<Lotto> purchaseTickets(final Wallet wallet) {
        List<Lotto> tickets = service.buyLottoTicket(wallet.getAmount());
        displayPurchasedTickets(tickets);
        return tickets;
    }

    private void displayPurchasedTickets(final List<Lotto> tickets) {
        outputView.print(LINE_BREAK + tickets.size() + Message.COUNTING.getValue());
        tickets.forEach(ticket -> outputView.print(ticket.getLottoNumberList().toString()));
    }

    private WinningNumbers readWinningNumbers() {
        try {
            String winningInput = readWinningNumbersInput();
            String bonusInput = readBonusNumberInput();
            return service.generateWinningNumbers(winningInput, bonusInput);
        } catch (IllegalArgumentException e) {
            outputView.print(e.getMessage());
            return readWinningNumbers();
        }
    }

    private String readWinningNumbersInput() {
        outputView.print(LINE_BREAK + Message.WINNING.getValue());
        return inputView.read();
    }

    private String readBonusNumberInput() {
        outputView.print(LINE_BREAK + Message.BONUS.getValue());
        return inputView.read();
    }

    private LottoResult checkResults(final List<Lotto> tickets, final WinningNumbers winningNumbers) {
        return service.checkLottoTickets(tickets, winningNumbers);
    }

    private void displayResults(final LottoResult result, final Wallet wallet) {
        displayStatistics(result);
        displayRateOfReturn(result, wallet);
    }

    private void displayStatistics(final LottoResult result) {
        outputView.print(LINE_BREAK + Message.RESULT_HEADER.getValue());
        outputView.print(Message.RESULT_DIVIDER.getValue());
        displayRankCount(LottoRank.FIFTH, result);
        displayRankCount(LottoRank.FOURTH, result);
        displayRankCount(LottoRank.THIRD, result);
        displayRankCount(LottoRank.SECOND, result);
        displayRankCount(LottoRank.FIRST, result);
    }

    private void displayRankCount(final LottoRank rank, final LottoResult result) {
        String message = getRankMessage(rank);
        int count = result.getCountByRank(rank);
        outputView.print(message + count + Message.COUNT_SUFFIX.getValue());
    }

    private String getRankMessage(final LottoRank rank) {
        if (rank == LottoRank.FIFTH) {
            return Message.MATCH_THREE.getValue();
        }
        if (rank == LottoRank.FOURTH) {
            return Message.MATCH_FOUR.getValue();
        }
        if (rank == LottoRank.THIRD) {
            return Message.MATCH_FIVE.getValue();
        }
        if (rank == LottoRank.SECOND) {
            return Message.MATCH_FIVE_BONUS.getValue();
        }
        return Message.MATCH_SIX.getValue();
    }

    private void displayRateOfReturn(final LottoResult result, final Wallet wallet) {
        long totalPrize = result.calculateTotalPrize();
        double rate = service.calculateRateOfReturn(wallet.getAmount(), totalPrize);
        outputView.print(Message.RATE_OF_RETURN.getValue() + rate + Message.RATE_SUFFIX.getValue());
    }
}
