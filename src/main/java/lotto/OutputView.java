package lotto;

import java.util.*;

public class OutputView {

    public void lottoListView(int money, List<Lotto> lottos){
        System.out.println(money / 1000 + "개를 구매했습니다.");
        for(Lotto lotto : lottos){
            System.out.println(lotto);
        }
    }

    public void lottoResultView(Map<String, Integer> rankCount){
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - " + rankCount.getOrDefault("5", 0) + "개");
        System.out.println("4개 일치 (50,000원) - " + rankCount.getOrDefault("4", 0) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + rankCount.getOrDefault("3", 0) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + rankCount.getOrDefault("2", 0) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + rankCount.getOrDefault("1", 0) + "개");
    }

    public void profitRateView(double profitRate){
        System.out.println("총 수익률은 " + profitRate + "%입니다.");
    }
}
