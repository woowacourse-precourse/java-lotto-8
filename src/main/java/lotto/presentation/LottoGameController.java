package lotto.presentation;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoIssuer;
import lotto.domain.LottoNumber;
import lotto.domain.Lottos;
import lotto.domain.MatchedResult;
import lotto.domain.WinningLottos;
import lotto.exception.DuplicateBonusNumberException;
import lotto.exception.InsufficientAmountException;
import lotto.exception.InvalidLottoSizeException;
import lotto.exception.InvalidNumberInputException;
import lotto.exception.LottoNumberOutOfRangeException;
import lotto.exception.NotMultipleOfLottoPriceException;
import lotto.presentation.view.InputView;
import lotto.presentation.view.OutputView;

public final class LottoGameController {

    private final LottoIssuer lottoIssuer;

    public LottoGameController(LottoIssuer lottoIssuer) {
        this.lottoIssuer = lottoIssuer;
    }

    public void run() {
        PurchaseResult purchaseResult = RepeatProcesser.retryOnInvalidInputAndPrintError(this::buyLottos);
        Lottos lottos = purchaseResult.lottos();
        OutputView.renderLottos(lottos);

        Lotto lotto = RepeatProcesser.retryOnInvalidInputAndPrintError(this::inputWinningLottoNumber);

        WinningLottos winningLottos = RepeatProcesser.retryOnInvalidInputAndPrintError(
                () -> this.inputBonus(lotto));

        MatchedResult matchedResult = lottos.matchAll(winningLottos);
        OutputView.renderStatistics(matchedResult,matchedResult.calcProfitRate(purchaseResult.amount()));
    }

    private ProcessResult<PurchaseResult> buyLottos() {
        try {
            int amount = InputView.readAmount();
            return ProcessResult.success(new PurchaseResult(amount, lottoIssuer.issue(amount)));
        } catch (NotMultipleOfLottoPriceException e) {
            String message = ErrorMessages.NOT_MULTIPLE_OF_LOTTO_PRICE.toMessage(e.getLottoPrice());
            return ProcessResult.error(message);
        } catch (InsufficientAmountException e) {
            String message = ErrorMessages.INSUFFICIENT_AMOUNT.toMessage(e.getLottoPrice());
            return ProcessResult.error(message);
        } catch (InvalidNumberInputException e) {
            String message = ErrorMessages.INVALID_NUMBER_INPUT.toMessage();
            return ProcessResult.error(message);
        }
    }

    private ProcessResult<Lotto> inputWinningLottoNumber() {
        try {
            List<LottoNumber> numbers = InputView.readWinningLottoNumbers();
            return ProcessResult.success(new Lotto(numbers));
        } catch (InvalidNumberInputException e) {
            String message = ErrorMessages.INVALID_NUMBER_INPUT.toMessage();
            return ProcessResult.error(message);
        } catch (InvalidLottoSizeException e) {
            String message = ErrorMessages.INVALID_LOTTO_SIZE.toMessage(Lotto.LOTTO_SIZE);
            return ProcessResult.error(message);
        } catch (LottoNumberOutOfRangeException e) {
            String message = ErrorMessages.LOTTO_NUMBER_OUT_RANGE.toMessage(LottoNumber.MIN_LOTTO_NUMBER,
                    LottoNumber.MAX_LOTTO_NUMBER);
            return ProcessResult.error(message);
        }
    }

    private ProcessResult<WinningLottos> inputBonus(Lotto winningLotto) {
        try {
            int bounderNumber = InputView.readBonusNumber();
            return ProcessResult.success(new WinningLottos(winningLotto, new LottoNumber(bounderNumber)));
        } catch (LottoNumberOutOfRangeException e) {
            String message = ErrorMessages.LOTTO_NUMBER_OUT_RANGE.toMessage(LottoNumber.MIN_LOTTO_NUMBER,
                    LottoNumber.MAX_LOTTO_NUMBER);
            return ProcessResult.error(message);
        } catch (InvalidNumberInputException e) {
            String message = ErrorMessages.INVALID_BOUNDER_NUMBER_INPUT.toMessage();
            return ProcessResult.error(message);
        } catch (DuplicateBonusNumberException e) {
            String message = ErrorMessages.DUPLICATE_BONUS_NUMBER.toMessage();
            return ProcessResult.error(message);
        }
    }
}
