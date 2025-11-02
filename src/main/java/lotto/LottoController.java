package lotto;

import java.util.List;

public class LottoController {
    private final Input input = new Input();
    private final LottoStore store = new LottoStore();

    public void run() {
        int purchaseAmount = input.readPurchaseAmount();
        List<Lotto> purchasedLottos = store.issueLottos(purchaseAmount);

        List<Integer> winningNumbers = input.readWinningNumbers();
        int bonusNumber = input.readBonusNumber();
        Lotto winningLottoObj = new Lotto(winningNumbers);

        WinningLotto winningLotto = new WinningLotto(winningLottoObj, bonusNumber);
        LottoResult lottoResult = new LottoResult();

        for (Lotto lotto : purchasedLottos) {
            Rank rank = winningLotto.match(lotto);
            lottoResult.addResult(rank);
        }

        lottoResult.printResult();
        double rate = lottoResult.calculateProfitRate(purchaseAmount);
        System.out.println("총 수익률은 " + rate + "%입니다.");
    }
}
