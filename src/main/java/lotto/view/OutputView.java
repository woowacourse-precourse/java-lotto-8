package lotto.view;

import java.util.List;
import lotto.domain.Lotto;

public class OutputView {

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printLottoList(List<Lotto> lottoList) {
        System.out.println();
        System.out.println(lottoList.size() + "개를 구매했습니다.");

        for (Lotto lotto : lottoList) {
            System.out.println(lotto.toString());
        }

        System.out.println();
    }
}
