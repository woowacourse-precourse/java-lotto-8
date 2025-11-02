package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        // 1. 구입 금액 입력
        PurchaseAmount purchaseAmount = inputPurchaseAmount();

        // 2. 로또 생성
        LottoMachine lottoMachine = new LottoMachine(purchaseAmount.getLottoCount());
        List<Lotto> purchasedLottos = lottoMachine.getLottos();
        printPurchasedLottos(purchasedLottos);
    }

    private static PurchaseAmount inputPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        return new PurchaseAmount(Integer.parseInt(input));
    }

    private static void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
        System.out.println();
    }


}
