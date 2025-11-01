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

        System.out.printf("3개 일치 (%,d원) - %d개%n",
                LottoRank.MATCH_4.getReward(),
                lottoRanking.getOrDefault(LottoRank.MATCH_4, 0));

        System.out.printf("4개 일치 (%,d원) - %d개%n",
                LottoRank.MATCH_3.getReward(),
                lottoRanking.getOrDefault(LottoRank.MATCH_3, 0));

        System.out.printf("5개 일치 (%,d원) - %d개%n",
                LottoRank.MATCH_2.getReward(),
                lottoRanking.getOrDefault(LottoRank.MATCH_2, 0));

        System.out.printf("5개 일치, 보너스 볼 일치 (%,d원) - %d개%n",
                LottoRank.MATCH_2_BONUS.getReward(),
                lottoRanking.getOrDefault(LottoRank.MATCH_2_BONUS, 0));

        System.out.printf("6개 일치 (%,d원) - %d개%n",
                LottoRank.MATCH_1.getReward(),
                lottoRanking.getOrDefault(LottoRank.MATCH_1, 0));

        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }
}
