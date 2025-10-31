package lotto.application.service;

import lotto.application.port.outbound.Provider;
import lotto.domain.common.PurchaseMoney;
import lotto.domain.lotto.LottoTickets;
import lotto.domain.lotto.WinningLotto;

public record LottoPorts(Provider<PurchaseMoney> purchaseMoneyProvider,
                         Provider<LottoTickets> lottoTicketsProvider,
                         Provider<WinningLotto> winningLottoProvider) {

    public void savePurchaseMoney(PurchaseMoney purchaseMoney) {
        purchaseMoneyProvider.save(purchaseMoney);
    }

    public PurchaseMoney getPurchaseMoney() {
        return purchaseMoneyProvider.getOrElseThrow();
    }

    public void saveLottoTickets(LottoTickets lottoTickets) {
        lottoTicketsProvider.save(lottoTickets);
    }

    public LottoTickets getLottoTickets() {

        return lottoTicketsProvider.getOrElseThrow();
    }

    public void saveWinningLotto(WinningLotto winningLotto) {
        winningLottoProvider.save(winningLotto);
    }

    public WinningLotto getWinningLotto() {

        return winningLottoProvider.getOrElseThrow();
    }
}
