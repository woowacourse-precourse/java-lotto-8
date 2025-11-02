package lotto.view;

import lotto.Lotto;
import lotto.LottoRank;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class OutputView {

    public void printLottos(List<Lotto> lottos){
        int size = lottos.size();
        System.out.println(size+"개를 구매했습니다.");

        for(Lotto lotto : lottos){
            List<Integer> numbers = new ArrayList<>(lotto.getNumbers());
            Collections.sort(numbers);
            System.out.println(lotto.getNumbers());
        }
        System.out.println();
    }

    public void printResult(Map<LottoRank, Integer> lottoRanking, double rate){
        System.out.println("당첨 통계");
        System.out.println("---");
        List<LottoRank> ranks = List.of(
                LottoRank.MATCH_4,
                LottoRank.MATCH_3,
                LottoRank.MATCH_2,
                LottoRank.MATCH_2_BONUS,
                LottoRank.MATCH_1
        );
        for (LottoRank rank : ranks) {
            printRankResult(rank, lottoRanking.getOrDefault(rank, 0));
        }
        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }

    public void printRankResult(LottoRank rank, int count){
        String description = rank.getMatchCount() + "개 일치";
        if(rank.isMatchBonus()){
            description += ", 보너스 볼 일치";
        }

        System.out.printf("%s (%,d원) - %d개%n",
                description,
                rank.getReward(),
                count);
    }
}
