package lotto.view;

import lotto.domain.WinningRecord;
import lotto.enums.InfoMessages;
import lotto.enums.WinningRecordStandard;

import static lotto.enums.InfoMessages.*;
import static lotto.enums.WinningRecordStandard.*;
import java.util.Arrays;

public class OutputView {
    public void printPurchasedLotto(long lottoNum, String purchasedLotto) {
        System.out.println(SHOW_PURCHASE_QUANTITY.format(lottoNum));
        System.out.println(purchasedLotto);
    }

    public void printWinningStatistics(WinningRecord winningRecord) {
        System.out.println(SHOW_WINNING_STATISTICS_TITLE.getMessage());

        Arrays.stream(WinningRecordStandard.values())
                .filter(standard -> standard != NO_REWARD)
                .forEach(standard -> {
                    InfoMessages messageTemplate = (standard == FIVE_WITH_BONUS)
                            ? SHOW_WINNING_STATISTICS_WITH_BONUS
                            : SHOW_WINNING_STATISTICS;

                    System.out.println(messageTemplate.format(
                            standard.getMatchNum(),
                            standard.getPrize(),
                            winningRecord.getCount(standard)
                    ));
                });

        System.out.println(SHOW_RATE_OF_RETURN.format(winningRecord.calculateProfit()));
    }
}
