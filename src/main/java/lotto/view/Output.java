package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoResult;

import java.util.List;

public class Output {
    public void printErrorMessage(String message) {
        System.out.println(message);
    }

    public void printPurchaseCount(int count) {
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public void printLottoResult(LottoResult result) {
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - " + result.getFifth() + "개");
        System.out.println("4개 일치 (50,000원) - " + result.getFourth() + "개");
        System.out.println("5개 일치 (1,500,000원) - " + result.getThird() + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + result.getSecond() + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + result.getFirst() + "개");
    }

    public void printYield(double yield) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", yield);
    }
}
