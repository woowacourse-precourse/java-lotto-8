package lotto.io;

import lotto.domain.Customer;
import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.util.Map;

public class Output {
    private final static String LOTTO_RESULT = "당첨 통계\n---";
    public static void printLottoCount(int number) {
        System.out.println("\n" + number + "개를 구매했습니다.");
    }

    public static void printLotto(Customer customer) {
        for (Lotto lotto : customer.lottoList()) {
            System.out.println(lotto);
        }
    }

    public static void printLottoMessage() {
        System.out.println(LOTTO_RESULT);
    }

    public static void printLottoRank(Map<Rank, Integer> rankCounts) {
        for (Rank rank : Rank.values()) {
            if (rank != Rank.MISS) {
                System.out.println(rank.getValue() + rankCounts.get(rank) + "개");
            }
        }
    }

    public static void printRate(double rate) {
        System.out.printf("총 수익률은 %.1f%%입니다.", rate);
    }

}
