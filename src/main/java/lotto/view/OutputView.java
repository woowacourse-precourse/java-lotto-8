package lotto.view;

import lotto.constant.LottoMessages;
import lotto.dto.LottoDto;
import lotto.dto.LottoResultDto;

import java.util.List;

public class OutputView {
    public void printOfBuyLotto(List<LottoDto> lottoDtoss) {
        System.out.printf(LottoMessages.BUY_LOTTO_MESSAGE, lottoDtoss.size());
        for (LottoDto lottoDto : lottoDtoss) {
            System.out.println(lottoDto.numbers());
        }
    }

    public void printWinningResult(List<LottoResultDto> lottoResultDtos) {
        System.out.println(LottoMessages.WINNING_RESULT_MESSAGE);
        System.out.println(LottoMessages.SEPARATE_BAR);
        for (LottoResultDto result : lottoResultDtos) {
            System.out.printf(LottoMessages.RESULT_MESSAGE, result.rankCount(),
                    bonusMessage(result), result.prize(), result.matchCount());
        }
    }

    private static String bonusMessage(LottoResultDto result) {
        if (result.hasBonus()) {
            return LottoMessages.BONUS_MESSAGE;
        }
        return LottoMessages.BLANK;
    }

    public void printProfit(double winningProfit) {
        System.out.printf(LottoMessages.TOTAL_PROFIT_MESSAGE, winningProfit);
    }
}
