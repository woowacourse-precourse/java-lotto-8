package lotto.presentation;

import java.util.List;
import lotto.Lotto;
import lotto.LottoIssuer;
import lotto.LottoNumber;
import lotto.exception.LottoNumberOutOfRangeException;
import lotto.exception.InsufficientAmountException;
import lotto.exception.InvalidLottoSizeException;
import lotto.exception.InvalidNumberInputException;
import lotto.exception.NotMultipleOfLottoPriceException;
import lotto.presentation.view.InputView;
import lotto.presentation.view.OutputView;

public final class LottoGameController {

    private final LottoIssuer lottoIssuer;

    public LottoGameController(LottoIssuer lottoIssuer) {
        this.lottoIssuer = lottoIssuer;
    }

    public void run() {
        List<Lotto> lottos = RepeatProcesser.retryOnInvalidInputAndPrintError(this::buyLottos);
        OutputView.renderLottos(lottos);
        Lotto lotto = RepeatProcesser.retryOnInvalidInputAndPrintError(this::createWinningLotto);
    }

    private ProcessResult<List<Lotto>> buyLottos() {
        try {
            int amount = InputView.readAmount();
            return ProcessResult.success(lottoIssuer.issue(amount));
        } catch (NotMultipleOfLottoPriceException e) {
            String message = ErrorMessages.NOT_MULTIPLE_OF_LOTTO_PRICE.toMessage(e.getLottoPrice());
            return ProcessResult.error(message);
        } catch (InsufficientAmountException e) {
            String message = ErrorMessages.INSUFFICIENT_AMOUNT.toMessage(e.getLottoPrice());
            return ProcessResult.error(message);
        }catch (InvalidNumberInputException e) {
            String message = ErrorMessages.INVALID_NUMBER_INPUT.toMessage();
            return ProcessResult.error(message);
        }
    }

    private ProcessResult<Lotto> createWinningLotto() {
        try {
            List<LottoNumber> numbers = InputView.readWinningLottoNumbers();
            return ProcessResult.success(new Lotto(numbers));
        }catch (InvalidNumberInputException e) {
            String message = ErrorMessages.INVALID_NUMBER_INPUT.toMessage();
            return ProcessResult.error(message);
        }catch (InvalidLottoSizeException e) {
            String message = ErrorMessages.INVALID_LOTTO_SIZE.toMessage(Lotto.LOTTO_SIZE);
            return ProcessResult.error(message);
        }catch (LottoNumberOutOfRangeException e) {
            String message = ErrorMessages.LOTTO_NUMBER_OUT_RANGE.toMessage(LottoNumber.MIN_LOTTO_NUMBER,LottoNumber.MAX_LOTTO_NUMBER);
            return ProcessResult.error(message);
        }
    }
}
