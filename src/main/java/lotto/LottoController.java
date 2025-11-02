package lotto;

import java.util.List;

public class LottoController {
    private final Input input = new Input();
    private final LottoStore store = new LottoStore();

    public void run() {
        int purchaseAmount = input.readPurchaseAmount();              // ① 구입 금액 입력
        List<List<Integer>> purchasedLottos = store.issueLottos(purchaseAmount); // ② 로또 발행

        List<Integer> winningNumbers = input.readWinningNumbers();    // ③ 당첨 번호 입력
        int bonusNumber = input.readBonusNumber();                    // ④ 보너스 번호 입력

        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        LottoResult lottoResult = new LottoResult();
        for (List<Integer> userLotto : purchasedLottos) {
            Rank rank = winningLotto.match(userLotto);
            lottoResult.addResult(rank);
        }

        lottoResult.printResult();                                    // ⑤ 당첨 통계 출력
        double rate = lottoResult.calculateProfitRate(purchaseAmount);
        System.out.println("총 수익률은 " + rate + "%입니다.");
    }
}
