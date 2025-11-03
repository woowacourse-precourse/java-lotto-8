package lotto.view;

import java.util.List;
import lotto.domain.DrawResult;
import lotto.domain.Lottos;

public class OutputView {
    private static final String REQUEST_AMOUNT_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String REQUEST_WINNING_BASE_NUMBER_MESSAGE = "당첨 번호를 입력해 주세요.";
    private static final String REQUEST_WINNING_BONUS_NUMBER_MESSAGE = "보너스 번호를 입력해 주세요.";
    private static final String PRINT_DRAW_RESULT_MESSAGE = "당첨 통계";
    private static final String PRINT_DRAW_RESULT_DELIMITER_LINE = "---";

    public void requestAmount() {
        printMessageWithLine(REQUEST_AMOUNT_MESSAGE);
    }

    public void printIssuedLottos(Lottos lottos) {
        printNewLine();
        printMessageWithLine(MessageFormatter.issuedLottoCountForm(lottos.getLottoCount()));
        printMessagesWithLine(MessageFormatter.lottosForm(lottos));
    }

    public void requestWinningBaseNumber() {
        printMessageWithLine(REQUEST_WINNING_BASE_NUMBER_MESSAGE);
    }

    public void requestWinningBonusNumber() {
        printMessageWithLine(REQUEST_WINNING_BONUS_NUMBER_MESSAGE);
    }

    public void printDrawResult(DrawResult drawResult) {
        printMessageWithLine(PRINT_DRAW_RESULT_MESSAGE);
        printMessageWithLine(PRINT_DRAW_RESULT_DELIMITER_LINE);
        printMessagesWithLine(MessageFormatter.drawResultForm(drawResult));
    }

    public void printProfitRate(double profitRate) {
        printMessageWithLine(MessageFormatter.profitRateForm(profitRate));
    }

    public void printMessagesWithLine(List<String> messages) {
        messages.forEach(System.out::println);
    }

    public void printMessageWithLine(String message) {
        System.out.println(message);
    }

    public void printNewLine() {
        System.out.println();
    }

}
