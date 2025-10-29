package lotto;

import java.util.function.Supplier;
import lotto.common.exception.LottoException;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoNumber;
import lotto.domain.LottoResult;
import lotto.domain.Money;
import lotto.domain.WinningLotto;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {

    public static void main(final String[] args) {
        final Money money = inputMoney();
        final LottoMachine lottoMachine = new LottoMachine(money);

        lottoMachine.printLottoTicket();

        final Lotto winningNumbers = inputWinningNumbers();
        final WinningLotto winningLotto = inputWinningLotto(winningNumbers);
        final LottoResult lottoResult = new LottoResult(lottoMachine, winningLotto);

        OutputView.printLottoResultHeader();
        lottoResult.printStatics();
    }

    private static Money inputMoney() {
        return retryOnException(() -> new Money(InputView.readBuyingMoney()));
    }

    private static Lotto inputWinningNumbers() {
        return retryOnException(() -> new Lotto(InputView.readWinningNumbers()));
    }

    private static WinningLotto inputWinningLotto(final Lotto winningNumbers) {
        return retryOnException(() -> {
            final LottoNumber bonusNumber = new LottoNumber(InputView.readBonusNumber());
            return new WinningLotto(winningNumbers, bonusNumber);
        });
    }

    private static <T> T retryOnException(final Supplier<T> action) {
        while (true) {
            try {
                return action.get();
            } catch (final LottoException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
