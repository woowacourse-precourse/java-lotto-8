package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.Lotto;
import java.util.List;

public class IOView {

    public String readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return Console.readLine();
    }

    public void printLottoCount(int count) {
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printError(String message) {
        System.out.println(message);
    }
}
