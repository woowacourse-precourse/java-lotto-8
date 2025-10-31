package lotto.presentation;

import java.util.List;
import lotto.Lotto;
import lotto.LottoIssuer;
import lotto.exception.InsufficientAmountException;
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
}
