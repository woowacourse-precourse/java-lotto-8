package lotto.view;

import lotto.domain.WinningRecord;
import lotto.enums.WinningRecordStandard;

import java.util.Arrays;

import static lotto.enums.InfoMessages.*;
import static lotto.enums.WinningRecordStandard.FIVE_WITH_BONUS;
import static lotto.enums.WinningRecordStandard.NO_REWARD;

public class OutputView {
    public void printPurchasedLotto(long lottoNum, String purchasedLotto) {
        System.out.println(SHOW_PURCHASE_QUANTITY.format(lottoNum));
        System.out.println(purchasedLotto);
    }

    public void printWinningStatistics(WinningRecord winningRecord) {
        System.out.println(SHOW_WINNING_STATISTICS_TITLE.getMessage());

        Arrays.stream(WinningRecordStandard.values())
                .filter(standard -> standard != NO_REWARD)
                .forEach(standard -> printWinningStatisticLine(standard, winningRecord));

        System.out.println(SHOW_RATE_OF_RETURN.format(winningRecord.calculateProfit()));
    }

    private void printWinningStatisticLine(WinningRecordStandard standard, WinningRecord winningRecord) {
        if (standard == FIVE_WITH_BONUS) {
            System.out.println(SHOW_WINNING_STATISTICS_WITH_BONUS.format(
                    standard.getMatchNum(),
                    standard.getPrize(),
                    winningRecord.getCount(standard)
            ));
            return;
        }

        System.out.println(SHOW_WINNING_STATISTICS.format(
                standard.getMatchNum(),
                standard.getPrize(),
                winningRecord.getCount(standard)
        ));
    }
}
