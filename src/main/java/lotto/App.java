package lotto;

import java.util.HashMap;
import java.util.List;
import service.LottoService;

public class App {

    private final LottoService lottoService;

    public App() {
        this.lottoService = new LottoService();
    }

    public void run() {
        int purchaseAmount = lottoService.getPurchaseAmount();
        List<Lotto> myLottos = lottoService.createLottos(purchaseAmount);
        List<Integer> answerNumber = lottoService.getAnswerNumbers();
        int bonusNumber = lottoService.getBonusNumber(answerNumber);
        HashMap<LottoRank, Integer> rank_counts = lottoService.getLottoResult(myLottos, answerNumber, bonusNumber);
        float yield = lottoService.getYield(rank_counts, purchaseAmount);
        lottoService.showResult(rank_counts, yield);
    }
}
