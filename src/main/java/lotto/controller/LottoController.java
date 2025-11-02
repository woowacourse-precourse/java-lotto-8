package lotto.controller;

import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.LottoRank;
import lotto.service.LottoService;
import lotto.service.LottoWinService;
import lotto.view.InputView;

public class LottoController {
    private final InputView inputView;
    private final LottoService lottoService;
    private final LottoWinService lottoWinService;

    public LottoController(InputView inputView, LottoService lottoService, LottoWinService lottoWinService) {
        this.inputView = inputView;
        this.lottoService = lottoService;
        this.lottoWinService = lottoWinService;
    }

    public void run() {
        // TODO: 돈 입력
        int money = inputView.getMoney();

        // 로또 구입
        List<Lotto> purchasedLottos = lottoService.purchases(money);

        // TODO: 구입한 로또 목록 출력

        // TODO: 당첨, 보너스 번호 입력
        List<Integer> winningNumbers = inputView.getLottoNumbers();
        int bonusNumber = inputView.getBonusNumbers();

        // 로또 당첨 결과 집계
        Map<LottoRank, Integer> lottoResult = lottoWinService.getWinningResult(
                bonusNumber, winningNumbers, purchasedLottos);

        // 수익률 집계
        double rateOfReturn = lottoWinService.rateOfReturn(money, lottoResult);

        // TODO: 당첨 내역 출력

        // TODO: 수익률 출력
    }
}
