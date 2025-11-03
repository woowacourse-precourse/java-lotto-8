package lotto.domain;

import java.util.List;

public class LottoTicket {

    private final List<Lotto> lottoTicket;

    public LottoTicket(List<Lotto> lottoTicket) {
        this.lottoTicket = lottoTicket;
    }

    public List<List<Integer>> getDrawnLotteryNumbers() {
        return lottoTicket.stream()
                .map(lotto -> lotto.getNumbers().stream()
                        .map(LottoBall::getNumber)
                        .toList())
                .toList();
    }

    public List<Lotto> getLottoTicket() {
        return lottoTicket;
    }
}
