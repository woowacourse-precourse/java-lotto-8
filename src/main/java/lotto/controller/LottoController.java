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
        // TODO: 돈 입력
        int money = inputView.getMoney();

        // 로또 구입
        List<Lotto> purchasedLottos = lottoService.purchases(money);

        // 구입한 로또 목록 출력
        outputView.purchasedLottos(purchasedLottos);

        // TODO: 당첨, 보너스 번호 입력
        List<Integer> winningNumbers = inputView.getLottoNumbers();
        Set<Integer> uniqueWinningNumbers = new HashSet<>(winningNumbers);

        int bonusNumber = inputView.getBonusNumbers(uniqueWinningNumbers);
        Set<Lotto> purchasedUniqueLottos = new HashSet<>(purchasedLottos);

        // 로또 당첨 결과 집계
        Map<LottoRank, Integer> lottoResult = lottoWinService.getWinningResult(
                bonusNumber, uniqueWinningNumbers, purchasedUniqueLottos);

        // TODO: 당첨 내역 출력
        outputView.showWinningResult(lottoResult);

        // 수익률 집계
        BigDecimal rateOfReturn = lottoWinService.rateOfReturn(money, lottoResult);

        // TODO: 수익률 출력
        outputView.showReturnOfRate(rateOfReturn);
    }
}
