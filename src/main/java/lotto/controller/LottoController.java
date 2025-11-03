package lotto.controller;

import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Draw;
import lotto.domain.Lotto;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoResult;
import lotto.domain.Money;
import lotto.domain.Rank;
import lotto.parser.NumberParser;
import lotto.parser.WinnerNumbersParser;
import lotto.ui.InputView;
import lotto.ui.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        Money money = getPurchaseAmount();
        outputView.printPurchaseQuantity(money.getQuantity());

        List<Lotto> purchaseLottos = generateLottosByMoney(money);
        outputView.printPurchaseLottos(purchaseLottos);

        List<Rank> DrawResults = correctDrew(purchaseLottos);
        LottoResult lottoResult = new LottoResult(DrawResults, money);
        outputView.printDrawResults(lottoResult.getSummary());
        outputView.printLottoRateOfReturn(lottoResult.calculateRateOfReturn());
    }

    private List<Lotto> generateLottosByMoney(Money money) {
        LottoGenerator lottoGenerator = new LottoGenerator(money);
        return lottoGenerator.generateRandomLottos();
    }

    private Money getPurchaseAmount() {
        while (true) {
            try {
                String input = inputView.readPurchaseAmount();
                int amount = NumberParser.parse(input);

                return new Money(amount);
            } catch (IllegalArgumentException e) {
                outputView.printMessage(e.getMessage());
            }
        }
    }

    private List<Rank> correctDrew(List<Lotto> purchaseLottos) {
        Lotto winnerLotto = getWinningLotto();
        BonusNumber bonusNumber = getBonusNumber();
        Draw draw = new Draw(winnerLotto, bonusNumber);

        return purchaseLottos.stream()
                .map(draw::correctLotto)
                .toList();
    }

    private BonusNumber getBonusNumber() {
        while (true) {
            try {
                String input = inputView.readBonusNumber();
                int bonusNumber = NumberParser.parse(input);

                return new BonusNumber(bonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printMessage(e.getMessage());
            }
        }
    }

    private Lotto getWinningLotto() {
        while (true) {
            try {
                String input = inputView.readWinnerLotto();
                List<Integer> winnerNumber = WinnerNumbersParser.parse(input);

                return new Lotto(winnerNumber);
            } catch (IllegalArgumentException e) {
                outputView.printMessage(e.getMessage());
            }
        }
    }
}
