package lotto.view;

import lotto.Lotto;
import lotto.model.LottoResult;

import java.util.List;

/**
 * 콘솔 출력을 담당한다.
 */
public class OutputView {

    private OutputView() {
    }

    /**
     * 예외 메시지를 에러 포맷으로 출력한다.
     */
    public static void printError(String message) {
        if (message.startsWith("[ERROR]")) {
            System.out.println(message);
            return;
        }
        System.out.println("[ERROR] " + message);
    }

    /**
     * 구매한 로또 목록을 출력한다.
     */
    public static void Lottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
        System.out.println();
    }

    /**
     * 당첨 통계와 수익률을 출력한다.
     */
    public static void printLottoResult(LottoResult result) {
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.printf("3개 일치 (5,000원) - %d개%n", result.fifth());
        System.out.printf("4개 일치 (50,000원) - %d개%n", result.fourth());
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", result.third());
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", result.second());
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", result.first());
        System.out.printf("총 수익률은 %.1f%%입니다.%n", result.returnValue());
    }
}
