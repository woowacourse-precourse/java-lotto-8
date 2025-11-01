package lotto.view;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import lotto.domain.Lotto;

public class LottoPrinter {
    private static final String PURCHASE_AMOUNT_PROMPT = "구입금액을 입력해 주세요.";

    public static void printPurchaseAmountPrompt() {
        System.out.println(PURCHASE_AMOUNT_PROMPT);
    }

    public static void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(Arrays.toString(lotto.getNumbers().toArray()));
        }
    }

    public static void printWinningDetails(HashMap<Integer, Integer> result) {

    }
}
