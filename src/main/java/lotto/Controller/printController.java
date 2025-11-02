package lotto.Controller;

import static lotto.Lotto.getLottoNumber;

public class printController {

    public static void printMoney(){
        int lottoMoney = getLottoNumber();
        System.out.println(lottoMoney*1000);
        System.out.println();
    }

    public static void printLottoMoney(){
        int lottoMoney = getLottoNumber();
        System.out.println(lottoMoney + "개를 구매했습니다.");
    }
}
