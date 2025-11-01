package lotto.controller;

import static lotto.global.Constants.LOTTO_PRICE;

import java.util.ArrayList;
import java.util.List;
import lotto.global.LottoNumbersGenerator;
import lotto.model.Lotto;
import lotto.model.LottoStatistics;
import lotto.model.PrizeNumbers;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        outputView.queryForLottoPurchase();
        int lottoPurchaseAmount = inputView.readLottoPurchaseAmount();
        int lottoCount = lottoPurchaseAmount / LOTTO_PRICE;

        outputView.printLottoCount(lottoCount);
        List<Lotto> lottos = purchaseLottos(lottoCount);
        outputView.printLottoNumbers(lottos);

        outputView.queryForPrizeNumbers();
        PrizeNumbers prizeNumbers = new PrizeNumbers(inputView.readPrizeNumbers());

        outputView.queryForBonusNumber();
        int bonusNumber = inputView.readBonusNumber();
        prizeNumbers.addBonusNumber(bonusNumber);

        LottoStatistics lottoStatistics = new LottoStatistics(lottos, prizeNumbers);
        lottoStatistics.calculate();
        outputView.printLottoStatistics(lottoStatistics.getStatistics());
        outputView.printTotalProfitRate(lottoStatistics.getTotalProfitRate());
    }

    public List<Lotto> purchaseLottos(int lottoCount) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < lottoCount; i++) {
            List<Integer> lottoNumbers = LottoNumbersGenerator.generateLottoNumbers();
            Lotto lotto = new Lotto(lottoNumbers);
            lottos.add(lotto);
        }

        return lottos;
    }
}
