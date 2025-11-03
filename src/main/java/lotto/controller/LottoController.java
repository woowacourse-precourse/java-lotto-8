package lotto.controller;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lotto.model.Lotto;
import lotto.model.LottoRank;
import lotto.service.LottoService;
import lotto.service.LottoWinService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;
    private final LottoWinService lottoWinService;

    public LottoController(InputView inputView, OutputView outputView,
                           LottoService lottoService, LottoWinService lottoWinService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoService = lottoService;
        this.lottoWinService = lottoWinService;
    }

    public void run() {
        // 로또 구입
        int money = inputView.getMoney();
        List<Lotto> purchasedLottos = lottoService.purchases(money);
        outputView.purchasedLottos(purchasedLottos);

        // 당첨 번호 및 보너스 번호 입력
        Set<Integer> winningNumbers = new HashSet<>(inputView.getLottoNumbers());
        int bonusNumber = inputView.getBonusNumbers(winningNumbers);

        // 당첨 집계 및 수익률 계산
        Map<LottoRank, Integer> lottoResult = lottoWinService.getWinningResult(
                bonusNumber, winningNumbers, new HashSet<>(purchasedLottos));
        BigDecimal rateOfReturn = lottoWinService.rateOfReturn(money, lottoResult);

        // 당첨 정보, 수익률 출력
        outputView.showWinningResult(lottoResult);
        outputView.showReturnOfRate(rateOfReturn);
    }
}
