package lotto.view;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Rank;

public class OutputView {

    public void printMyLottery(List<Lotto> lottoList){
        System.out.printf("\n%d개를 구매했습니다.\n", lottoList.size());
        for(Lotto lotto : lottoList){
            List<Integer> numList = lotto.getNumbers();
            System.out.println(numList);
        }
    }

    private void printRank(){
        System.out.println("\n당첨 통계");
        System.out.println("---");
    }

    public void printMyRank(Map<Rank, Integer> rankList){
        printRank();
        Rank[] ranks = Rank.values();
        Arrays.sort(ranks, (r1, r2) -> Integer.compare(r1.getPrice(), r2.getPrice()) );
        for(Rank rank : ranks){
            Integer count = rankList.get(rank);
            if(count == null){
                count = 0;
            }
            if(!rank.equals(Rank.FAIL)){
                System.out.printf(rank.getInfo() + " (%,d원) - %d개\n", rank.getPrice(), count);
            }
        }
    }

    public void printInsertMoney(){
        System.out.println("구입 금액을 입력해 주세요.");
    }

    public void printLottoNumbersInfo(){
        System.out.println("\n당첨 번호를 입력해 주세요.");
    }

    public void printBonusNumbersInfo(){
        System.out.println("\n보너스 번호를 입력해 주세요.");
    }

    public void printRevenue(String revenue){
        System.out.printf("총 수익률은 %s%%입니다.\n", revenue);
    }

}
