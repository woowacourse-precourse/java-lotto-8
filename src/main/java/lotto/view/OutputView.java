package lotto.view;

import lotto.domain.Lotto;
import lotto.util.LottoConverter;

import java.util.List;

public class OutputView {

    public void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            printLottoNumbers(lotto);
        }
    }

    public void printError(String message) {
        System.out.println(message);
    }

    private void printLottoNumbers(Lotto lotto) {
        String numbers = LottoConverter.integerListToString(lotto.getNumbers());
        System.out.println("[" + numbers + "]");
    }
}
