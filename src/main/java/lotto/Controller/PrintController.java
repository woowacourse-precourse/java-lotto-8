package lotto.Controller;

import java.util.Arrays;

import static lotto.LottoNumber.getLottoNumber;
import static lotto.LottoNumber.getPickUpNumbers;

public class PrintController {

    public static void printMoney(){
        int lottoMoney = getLottoNumber();
        System.out.println(lottoMoney*1000);
        System.out.println();
    }

//    public static void printLottoMoney(){
//        int lottoMoney = getLottoNumber();
//        System.out.println(lottoMoney + "개를 구매했습니다.");
//    }

    public void printLottoNumberList(){
        int[][] lottoNumber = getPickUpNumbers();
        Arrays.stream(lottoNumber).map(Arrays::stream).forEach(System.out::println);
        System.out.println();
    }
}
