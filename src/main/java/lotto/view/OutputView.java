package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.domain.LottoRank;
import lotto.dto.LottoDto;
import lotto.util.ViewMessages;

public class OutputView {

    public void printLottoQuantity(int quantity) {
        System.out.println(String.format(ViewMessages.LOTTO_QUANTITY.get(), quantity));
    }

    public void printIssuedLotto(List<LottoDto> issuedlotto) {
        issuedlotto.stream()
                .map(lottoDto -> lottoDto.numbers().toString())
                .forEach(string -> System.out.println(string));
        System.out.println();
    }

    public void printWinningStatistics(Map<LottoRank, Integer> results) {
        System.out.println(ViewMessages.WINNING_STATISTICS_HEADER.get());
        System.out.println(String.format(ViewMessages.FIFTH_RANK_MESSAGE.get(), results.get(LottoRank.FIFTH)));
        System.out.println(String.format(ViewMessages.FOURTH_RANK_MESSAGE.get(), results.get(LottoRank.FOURTH)));
        System.out.println(String.format(ViewMessages.THIRD_RANK_MESSAGE.get(), results.get(LottoRank.THIRD)));
        System.out.println(String.format(ViewMessages.SECOND_RANK_MESSAGE.get(), results.get(LottoRank.SECOND)));
        System.out.println(String.format(ViewMessages.FIRST_RANK_MESSAGE.get(), results.get(LottoRank.FIRST)));

    }

    public void printProfitRate(double profitRate) {
        System.out.println(String.format(ViewMessages.PROFIT_RATE_MESSAGE.get(), profitRate));
    }
}
