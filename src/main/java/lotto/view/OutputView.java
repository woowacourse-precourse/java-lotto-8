package lotto.view;

import lotto.service.Lotto;
import lotto.service.LottoResult;

import java.util.List;
import java.util.Map;

public class OutputView {
    static void printBuyAmountRequest() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    static void printWinningNumberRequest() {
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    static void printBonusNumberRequest() {
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public static void printBuyAmount(int amount) {
        System.out.println(String.format("%d개를 구매했습니다.", amount));
    }

    public static void printLottoNumber(List<Integer> lottoNumber) {
        System.out.println(lottoNumber.toString());
    }

    public static void printLottoNumbers(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            printLottoNumber(lotto.getNumbers());
        }
    }

}
