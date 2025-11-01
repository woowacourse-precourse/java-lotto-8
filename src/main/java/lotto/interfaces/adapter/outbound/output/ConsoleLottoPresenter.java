package lotto.interfaces.adapter.outbound.output;

import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.Result;
import lotto.application.port.inbound.model.WinningStatistic;
import lotto.interfaces.adapter.outbound.OutputMessages;
import lotto.interfaces.adapter.outbound.WinningPlaceMessage;

import java.text.DecimalFormat;
import java.util.Comparator;
import java.util.List;

public class ConsoleLottoPresenter implements LottoOutput {
    private static final String ERROR_DEFAULT_MESSAGE = "[ERROR] ";
    private static final Comparator<WinningStatistic> BY_ORDINAL_DESCENDING = Comparator.comparingInt(WinningStatistic::ordinal).reversed();
    private static final DecimalFormat decimalFormat = new DecimalFormat("#,##0.0");

    @Override
    public void askPurchaseMoneyPrompt() {
        System.out.print(OutputMessages.PURCHASE_MONEY_PROMPT.formatObject());
    }

    @Override
    public void purchaseLottoCountDisplay(long purchaseCount) {
        System.out.print(OutputMessages.PURCHASE_LOTTO_TICKETS_HEADER.formatObject(purchaseCount));
    }

    @Override
    public void purchaseLottoTicketsDisplay(List<LottoRow> lottoRows) {
        lottoRows.stream()
                .map(LottoRow::numbers)
                .forEach(this::displayNumbers);
    }

    @Override
    public void askWinningLottoPrompt() {
        System.out.print(OutputMessages.WINNING_NUMBER_PROMPT.formatObject());
    }

    @Override
    public void askBonusNumberPrompt() {
        System.out.print(OutputMessages.BONUS_NUMBER_PROMPT.formatObject());
    }

    @Override
    public void resultDisplay(Result result) {
        System.out.print(OutputMessages.WINNING_RESULT_HEADER.formatObject());

        result.winningStatistics()
                .stream()
                .sorted(BY_ORDINAL_DESCENDING)
                .forEach(this::winningStatisticDisplayBody);

        String profit = decimalFormat.format(result.totalAmountPercentage());
        System.out.print(OutputMessages.WINNING_RESULT_PROFIT_BODY.formatObject(profit));

    }

    @Override
    public void exceptionDisplay(String message) {
        System.out.println(ERROR_DEFAULT_MESSAGE.concat(message));
    }

    private void winningStatisticDisplayBody(WinningStatistic statistic) {
        String message = WinningPlaceMessage.findByCode(statistic.code());
        System.out.print(OutputMessages.WINNING_RESULT_STATISTICS_BODY.formatObject(message, statistic.quantity()));
    }

    private void displayNumbers(List<Integer> numbers) {
        System.out.print(OutputMessages.PURCHASE_LOTTO_TICKETS_BODY.formatObject(numbers));
    }
}
