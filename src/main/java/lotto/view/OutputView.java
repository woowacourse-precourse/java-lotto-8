package lotto.view;

import static lotto.view.resource.StringResources.OUTPUT_VIEW_FINAL_PROFIT_RATE_FORMAT;
import static lotto.view.resource.StringResources.OUTPUT_VIEW_FINAL_RANK_FORMAT;
import static lotto.view.resource.StringResources.OUTPUT_VIEW_FINAL_TITLE;
import static lotto.view.resource.StringResources.OUTPUT_VIEW_PURCHASE_AMOUNT;

import java.util.Map;
import lotto.domain.Rank;
import lotto.global.dto.LottosDto;

public class OutputView {

    public void printLottos(LottosDto lottosDto) {
        System.out.println(lottosDto.lottos().size() + OUTPUT_VIEW_PURCHASE_AMOUNT.getMessage());

        lottosDto.lottos().forEach(lottoDto ->
                System.out.println(lottoDto.numbers())
        );
    }

    public void printStatistics(Map<Rank, Integer> rankResults, double profitRate) {
        System.out.println(OUTPUT_VIEW_FINAL_TITLE.getMessage());
        System.out.println("---");
        for (Rank rank : Rank.values()) {
            if (rank == Rank.NONE) {
                continue;
            }
            System.out.printf(OUTPUT_VIEW_FINAL_RANK_FORMAT.getMessage(),
                    rank.getLabel(),
                    rankResults.getOrDefault(rank, 0));
        }
        System.out.printf(OUTPUT_VIEW_FINAL_PROFIT_RATE_FORMAT.getMessage(), profitRate);
    }
}
