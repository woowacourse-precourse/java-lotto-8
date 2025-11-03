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
        LottoTicket autoTicket = createAutoTicket(lottoPurchaseAmount);
        WinningLottoNumbers winningLottoNumbers = readWinningNumbers();
        LottoResult lottoResultSummary = LottoResult.from(autoTicket, winningLottoNumbers, lottoPurchaseAmount);
        outputView.printStatistics(lottoResultSummary);
    }

    private LottoPurchaseAmount readPurchaseAmount() {
        try {
            LottoPurchaseAmount amount = LottoPurchaseAmount.parse(inputView.inputAmount());
            outputView.printBuyingLottoQuantity(amount);
            return amount;
        } catch (IllegalArgumentException e) {
            outputView.printException(e);
            return readPurchaseAmount();
        }
    }

    private LottoTicket createAutoTicket(LottoPurchaseAmount amount) {
        LottoTicket ticket = lottoAgency.createAutoTicket(amount);
        outputView.printLottoTicket(ticket);
        return ticket;
    }

    private WinningLottoNumbers readWinningNumbers() {
        Lotto winning = createLotto();
        LottoBall bonus = createBonusBall();
        return new WinningLottoNumbers(winning, bonus);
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
