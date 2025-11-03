package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;

public class IoHandler {
    public static String readMoney(){
        System.out.println("구입금액을 입력해 주세요.");
        return Console.readLine();
    }

    public static void printLotto(int lottoCounts, List<Lotto> publishedLottos){
        System.out.println();
        System.out.println(lottoCounts + "개를 구매했습니다.");
        for (Lotto lotto : publishedLottos) {
            System.out.println(lotto.printNumbers());
        }
    }

    public static String readWinningNumbers(){
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
        return Console.readLine();
    }

    public static String readBonusWinningNumber(){
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        return Console.readLine();
    }

    public static void printStatistics(LottoResult result) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        Map<LottoRank, Integer> resultMap = result.getResultMap();
        for (LottoRank rank : LottoRank.values()) {
            int count = resultMap.getOrDefault(rank, 0);
            System.out.println(rank.getDescription() + " - " + count + "개");
        }

        DecimalFormat df = new DecimalFormat("#,##0.0");
        System.out.println("총 수익률은 " + df.format(result.getProfitRate()) + "%입니다.");
    }
}
