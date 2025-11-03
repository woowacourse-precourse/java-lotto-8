package lotto.view;


import lotto.domain.Amount;
import lotto.domain.Lotto;
import lotto.domain.PlayerLotto;

import java.util.List;

import static lotto.message.OutputMessage.PURCHASE_OUTPUT_MESSAGE;
import static lotto.message.OutputMessage.RESULT_HEAD_OUTPUT_MESSAGE;
import static lotto.message.ResultMessage.SAME_3_RESULT_MESSAGE;
import static lotto.message.ResultMessage.SAME_4_RESULT_MESSAGE;
import static lotto.message.ResultMessage.SAME_5_RESULT_MESSAGE;
import static lotto.message.ResultMessage.SAME_5_BONUS_RESULT_MESSAGE;
import static lotto.message.ResultMessage.SAME_6_RESULT_MESSAGE;
import static lotto.message.ResultMessage.MARGIN_RESULT_MESSAGE;

public class OutputView {
    private final String LOTTO_FRONT_PARENTHESES = "[";
    private final String LOTTO_REAR_PARENTHESES = "]";
    private final long PRICE_3 = 5000;
    private final long PRICE_4 = 500000;
    private final long PRICE_5 = 1500000;
    private final long PRICE_5_BONUS = 30000000;
    private final long PRICE_6 = 2000000000;

    public void writeLottoList(PlayerLotto playerLotto) {
        System.out.println(playerLotto.size() + PURCHASE_OUTPUT_MESSAGE.getMessage());
        System.out.println(getAllLottoLine(playerLotto));
    }

    public void printFinalResult(List<List<Integer>> result, Amount amount) {
        StringBuilder resultMessage = getResultMessage(result, amount);
        System.out.print(resultMessage);
    }

    private StringBuilder getResultMessage(List<List<Integer>> result, Amount amount) {
        StringBuilder resultMessage = new StringBuilder();
        resultMessage.append(RESULT_HEAD_OUTPUT_MESSAGE.getMessage());
        int count = result.get(0).size();
        resultMessage.append(SAME_3_RESULT_MESSAGE.getMessage(count));
        count = result.get(1).size();
        resultMessage.append(SAME_4_RESULT_MESSAGE.getMessage(count));
        count = result.get(2).size();
        resultMessage.append(SAME_5_RESULT_MESSAGE.getMessage(count));
        count = result.get(3).size();
        resultMessage.append(SAME_5_BONUS_RESULT_MESSAGE.getMessage(count));
        count = result.get(4).size();
        resultMessage.append(SAME_6_RESULT_MESSAGE.getMessage(count));
        resultMessage.append(printMargin(result, amount));
        return resultMessage;
    }

    private String printMargin(List<List<Integer>> result, Amount amount) {
        int count = result.get(0).size();
        long total = count * PRICE_3;
        count = result.get(1).size();
        total += count * PRICE_4;
        count = result.get(2).size();
        total += count * PRICE_5;
        count = result.get(3).size();
        total += count * PRICE_5_BONUS;
        count = result.get(4).size();
        total += count * PRICE_6;
        double margin = ((double) total / (amount.getCount() * 1000)) * 100;
        return MARGIN_RESULT_MESSAGE.getMessage(margin);
    }

    private StringBuilder getAllLottoLine(PlayerLotto playerLotto) {
        StringBuilder allLottoLine = new StringBuilder();
        for (int i = 0; i < playerLotto.size(); i++) {
            appendLottoLine(allLottoLine, playerLotto.getLotto(i));
        }
        return allLottoLine;
    }

    private void appendLottoLine(StringBuilder allLottoLine, Lotto lotto) {
        allLottoLine.append(completionOneLottoLine(lotto))
                .append("\n");
    }

    private String completionOneLottoLine(Lotto lotto) {
        return LOTTO_FRONT_PARENTHESES + lotto.toString() + LOTTO_REAR_PARENTHESES;
    }
}
