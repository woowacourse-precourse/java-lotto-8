package controller;

import domain.*;
import view.InputView;
import view.OutputView;

public class LottoController {

    private static final int UNIT = 1_000;

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoGenerator lottoGenerator;
    private final LottoResult lottoResult;

    public LottoController(InputView inputView,
                           OutputView outputView,
                           LottoGenerator lottoGenerator,
                           LottoResult lottoResult
    ) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoGenerator = lottoGenerator;
        this.lottoResult = lottoResult;
    }

    public void run() {
        int amount = inputView.readPurchaseAmount();
        Lottos lottos = lottoGenerator.getLottos(amount / UNIT);

        inputView.showPurchasedLottos(lottos);

        Lotto winningLotto = inputView.readWinningLotto();
        int bonusNumber = inputView.readBonusNumber();

        calculate(lottoResult, lottos, winningLotto, bonusNumber);

        outputView.render(lottoResult, amount);
    }

    private void calculate(LottoResult lottoResult, Lottos lottos, Lotto winningLotto, int bonusNumber) {
        for (Lotto lotto : lottos) {
            int matchCount = getMatchCount(lotto, winningLotto);
            boolean matchBonus = isMatchBonus(lotto, bonusNumber);

            LottoRank lottoRank = LottoRank.valueOf(matchCount, matchBonus);
            lottoResult.add(lottoRank);
        }
    }

    private int getMatchCount(Lotto lotto, Lotto winningLotto) {
        return lotto.retainAll(winningLotto);
    }

    private boolean isMatchBonus(Lotto lotto, int bonusNumber) {
        return lotto.contains(bonusNumber);
    }
}
