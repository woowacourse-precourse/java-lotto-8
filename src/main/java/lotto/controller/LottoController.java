package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoBall;
import lotto.domain.LottoPurchaseAmount;
import lotto.domain.LottoResult;
import lotto.domain.LottoTicket;
import lotto.domain.WinningLottoNumbers;
import lotto.util.LottoAgency;
import lotto.util.LottoNumbersSplitter;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoAgency lottoAgency;

    public LottoController(
            InputView inputView,
            OutputView outputView,
            LottoAgency lottoAgency
    ) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoAgency = lottoAgency;
    }

    public void start() {
        LottoPurchaseAmount lottoPurchaseAmount = readPurchaseAmount();
        outputView.printBuyingLottoQuantity(lottoPurchaseAmount);

        LottoTicket autoTicket = lottoAgency.createAutoTicket(lottoPurchaseAmount);
        outputView.printLottoTicket(autoTicket);

        Lotto winningLotto = createLotto();
        LottoBall bonusBall = createBonusBall();
        WinningLottoNumbers winningLottoNumbers = new WinningLottoNumbers(winningLotto, bonusBall);
        LottoResult lottoResultSummary = LottoResult.from(autoTicket, winningLottoNumbers, lottoPurchaseAmount);
        outputView.printStatistics(lottoResultSummary);
    }

    private LottoPurchaseAmount readPurchaseAmount() {
        try {
            return LottoPurchaseAmount.parse(inputView.inputAmount());
        } catch (IllegalArgumentException e) {
            outputView.printException(e);
            return readPurchaseAmount();
        }
    }

    private Lotto createLotto() {
        List<String> strings = LottoNumbersSplitter.splitLottoNumber(inputView.inputWiningLottoNumbers());

        try {
            return Lotto.ofBalls(strings.stream()
                    .map(LottoBall::parse)
                    .toList());
        } catch (IllegalArgumentException e) {
            outputView.printException(e);
            return createLotto();
        }
    }

    private LottoBall createBonusBall() {
        try {
            return LottoBall.parse(inputView.inputWiningBonusLottoNumber());
        } catch (IllegalArgumentException e) {
            outputView.printException(e);
            return createBonusBall();
        }
    }
}
