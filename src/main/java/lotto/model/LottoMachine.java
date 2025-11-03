package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LottoMachine {
    List<Lotto> lottos = new ArrayList<>();
    int[] result = new int[6];

    public LottoMachine(int lottoCount) {
        for (int i = 0; i < lottoCount; i++) {
            Lotto lotto = new Lotto(generateRandomNumber());
            lottos.add(lotto);
        }
    }

    public void setResult(WinnerNumber winnerNumber) {

        for (Lotto lotto : lottos) {

            Prize prize = lotto.matchToWinnerNumber(winnerNumber, winnerNumber.bonusNumber);
            result[prize.ordinal()]++;
        }
    }

    public static List<Integer> generateRandomNumber() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1,45, 6);

        return numbers;
    }

    public void printLottos() {

        System.out.println(lottos.size() + "개를 구매했습니다.");

        for (Lotto lotto : lottos) {
            lotto.print();
        }
    }

    public void printResult() {

        double earning = 0;
        System.out.println("당첨 통계");
        System.out.println("---");

        System.out.println("3개 일치 (5,000원) - " + result[1] + "개");
        earning += result[1] * 5000;
        System.out.println("4개 일치 (50,000원) - " + result[2] + "개");
        earning += result[2] * 50000;
        System.out.println("5개 일치 (1,500,000원) - " + result[3] + "개");
        earning += result[3] * 1500000;
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + result[4] + "개");
        earning += result[4] * 30000000;
        System.out.println("6개 일치 (2,000,000,000원) - " + result[5] + "개");
        earning += result[5] * 2000000000;

        System.out.printf("총 수익률은 %.1f%%입니다.", (earning / (lottos.size() * 1000)) * 100);
    }
}
