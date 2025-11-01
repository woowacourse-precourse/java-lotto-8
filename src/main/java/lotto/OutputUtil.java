package lotto;

import java.util.List;
import java.util.Map;

public class OutputUtil {

    public static void amountInputExplanation() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public static void boughtLottoAmount(List<Lotto> boughtLottos) {
        System.out.println("\n" + boughtLottos.size() + "개를 구매했습니다.");
        for (Lotto boughtLotto : boughtLottos) {
            System.out.println("[" + boughtLotto.getLottoNumbers() + "]");
        }
    }

    public static void winningNumberInputExplanation() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
    }

    public static void bonusNumberInputExplanation() {
        System.out.println("\n보너스 번호를 입력해 주세요.");
    }

    public static void matchingSituation(Map<MatchingCount, Integer> matchingSituation) {
        System.out.println("\n당첨 통계");
        System.out.println("___");
        for (MatchingCount matchingCount : matchingSituation.keySet()) {
            if (matchingCount.getMatchingCount() >= 3) {
                System.out.print(matchingCount.getExplain() + " - ");
                System.out.println(matchingSituation.get(matchingCount) + "개");
            }
        }
    }

    public static void returnRate(double returnRate) {
        System.out.println("총 수익률은 " + returnRate + "%입니다.");
    }
}
