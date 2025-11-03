package lotto.view;

import lotto.domain.LottoTickets;

public class OutputView {
    private OutputView() {
    }

    public static void printLottoTickets(LottoTickets lottoTickets) {
        System.out.println(lottoTickets.getLottoTickets().size() + "개를 구매했습니다.");
        lottoTickets.getLottoTickets().forEach(
                lotto -> System.out.println(lotto.getNumbers())
        );
    }
}
