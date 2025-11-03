package view;

import constants.LottoSettingConstants;
import data.LottoBatch;
import data.LottoResult;
import lotto.Lotto;

import java.util.*;

public class OutputView {
    private List<LottoResult> placements = new ArrayList<>(List.of(
                LottoResult.FIFTH_PLACE, LottoResult.FOURTH_PLACE, LottoResult.THIRD_PLACE,
                LottoResult.SECOND_PLACE, LottoResult.FIRST_PLACE
        ));

    public void printLottoDraftResult(List<List<Integer>> batch) {
        System.out.println(String.format("%d개를 구매했습니다.", batch.size()));
        for (List<Integer> single: batch){
            System.out.println(single.toString());
        }
    }

    public void printResult(List<Integer> winningNumberCount, List<Integer> bonusNumberCount) {
        System.out.println("당첨 통계\n---");

        for (int i = 0; i < 5; i++ ) {
            LottoResult currentPlacement = placements.get(i);
            int currentPlacementCount = getPlacementCount(winningNumberCount,
                    bonusNumberCount, currentPlacement);

            System.out.println(buildPlacementMessage(currentPlacement, currentPlacementCount));
        }
    }

    public void printYield(List<Integer> winningNumberCount, List<Integer> bonusNumberCount) {
        int total = LottoSettingConstants.LOTTO_PRICE * winningNumberCount.size();
        int yield = 0;

        for (int i = 0; i < 5; i++ ) {
            LottoResult currentPlacement = placements.get(i);
            int currentPlacementCount = getPlacementCount(winningNumberCount,
                    bonusNumberCount, currentPlacement);

            yield += currentPlacement.getPrizeMoney() * currentPlacementCount;
        }

        float percentage = 100 * ((float)  yield / total);
        System.out.println(String.format("총 수익률은 %.1f%%입니다.", percentage));
    }

    private int getPlacementCount(List<Integer> winningNumberCount, List<Integer> bonusNumberCount, LottoResult toCount) {
        int count = 0;
        for (int i = 0; i < winningNumberCount.size(); i++) {
            if (LottoResult.getResult(winningNumberCount.get(i),bonusNumberCount.get(i)) == toCount){
                count += 1;
            }
        }
        return count;
    }

    private String buildPlacementMessage(LottoResult currentPlacement, int currentPlacementCount) {
        String message;
        if (currentPlacement  == LottoResult.SECOND_PLACE) {
            message = String.format("%d개 일치, 보너스 볼 일치 (%,d원) - %d개",
                    LottoResult.SECOND_PLACE.getMatchCount(), LottoResult.SECOND_PLACE.getPrizeMoney(),
                    currentPlacementCount);
        } else {
            message = String.format("%d개 일치 (%,d원) - %d개",
                    currentPlacement.getMatchCount(), currentPlacement.getPrizeMoney(),
                    currentPlacementCount);
        }

        return message;
    }
}
