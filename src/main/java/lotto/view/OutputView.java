package lotto.view;

import lotto.domain.Lotto;

import java.util.List;

public class OutputView {
    public void printLotto(List<Lotto> ticket) {
        System.out.println(ticket.size() + "개를 구매했습니다.");
        for (Lotto lotto : ticket) {
            System.out.println(lotto.getNum());
        }
        System.out.println();
    }
}
