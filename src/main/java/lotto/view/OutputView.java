package lotto.view;

import lotto.domain.Lotto;

import java.util.List;

public final class OutputView {
    private OutputView() {}

    public static void printPurchased(List<Lotto> tickets) {
        System.out.println();
        System.out.println(tickets.size() + "개를 구매했습니다.");
        for (Lotto t : tickets) {
            System.out.println(t.numbers());
        }
        System.out.println();
    }
}