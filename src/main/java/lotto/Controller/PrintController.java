package lotto.Controller;

import java.util.Arrays;
import java.util.stream.Collectors;

import static lotto.LottoNumber.getLottoNumber;
import static lotto.LottoNumber.getPickUpNumbers;

public class PrintController {

    public static void printMoney(){
        int lottoMoney = getLottoNumber();
        System.out.println(lottoMoney*1000);
        System.out.println();
    }

    public static void printLottoMoney(){
        int lottoMoney = getLottoNumber();
        System.out.println(lottoMoney + "개를 구매했습니다.");
    }

    public static void printLottoNumberList(){
        int[][] lottoNumber = getPickUpNumbers();
        Arrays.stream(lottoNumber)
                .map(Arrays::toString)   // int[] → "[1, 2, 3, 4, 5, 6]"
                .forEach(System.out::println);
        System.out.println();

        System.out.println();
    }

    public static void printDraw(int[] Draw){
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - " + Draw[0] + "개");
        System.out.println("4개 일치 (50,000원) - " + Draw[1] + "개");
        System.out.println("5개 일치 (1,500,000원) - " + Draw[2] + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + Draw[3] + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + Draw[4] + "개");
        profit(Draw);
    }

    private static void profit(int[] Draw){
        long totalMoney = getLottoNumber()* 1000L;
        long totalProfit = (Draw[0]* 5000L)+(Draw[1]* 50000L)+(Draw[2]* 1500000L)+(Draw[3]* 30000000L)+(Draw[4]* 2000000000L);
        double rateOfReturn = ((double)totalProfit / totalMoney) * 100.0;
        System.out.printf("총 수익률은 %.1f%%입니다.\n", rateOfReturn);

    }
}
