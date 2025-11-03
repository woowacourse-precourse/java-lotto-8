package lotto.view;

import lotto.Lotto;
import lotto.model.Customer;
import lotto.model.LottoMachine;
import static lotto.model.Prize.*;

import java.util.ArrayList;
import java.util.Collections;

public class OutputView {
    public static void printDrawedLottoList(Customer customer) {
        System.out.println("\n" + customer.drawedLotto.size() + "개를 구매했습니다.");
        for(Lotto lotto : customer.drawedLotto) {
            lotto.printLottoNumbers();
        }
    }

    public static void printLottoResult() {
        System.out.println("\n당첨 통계\n---");
        System.out.println("3개 일치 (5,000원) - " + Collections.frequency(LottoMachine.prizeOfLotto, FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + Collections.frequency(LottoMachine.prizeOfLotto, FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + Collections.frequency(LottoMachine.prizeOfLotto, THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + Collections.frequency(LottoMachine.prizeOfLotto, SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + Collections.frequency(LottoMachine.prizeOfLotto, FIRST) + "개");
    }

    public static void printProfit(double profit) {
        System.out.println("총 수익률은 " + String.format("%.1f", profit) + "%입니다.");
    }
}
