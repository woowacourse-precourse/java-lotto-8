package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        List<Lotto> lottos = new ArrayList<Lotto>();

        System.out.println("구입금액을 입력해주세요.");
        String purchasePriceInput = Console.readLine();
        int purchasePrice = Integer.parseInt(purchasePriceInput);

        int amount = purchasePrice / 1000;

        System.out.println(amount + "개를 구매했습니다.");

        for (int i = 0; i < amount; i++) {
            Lotto lotto = new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6));
            lottos.add(lotto);
            System.out.println(lotto.getNumbers());
        }
    }
}
