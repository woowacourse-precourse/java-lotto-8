package lotto.view;

import lotto.domain.Lotto;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class OutputView {

    public static void printError(String message) {
        System.out.println(message);
    }

    // 구매한 로또의 수량과 번호 출력
    public static void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getSortedNumbers().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", ", "[", "]")));
        }
    }
}