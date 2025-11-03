package lotto.controller;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import lotto.exception.RetryExceptionHandler;
import lotto.model.Lotto;
import lotto.model.LottoResultCount;
import lotto.model.LottoService;
import lotto.model.LottoWinningNumber;
import lotto.model.Lottos;
import lotto.model.Money;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    public static final BigDecimal PERCENT_DECIMAL = new BigDecimal(100);
    private static final int BIG_DECIMAL_SCALE = 2;
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;
    private final RetryExceptionHandler handler = new RetryExceptionHandler();

    public LottoController(InputView inputView, OutputView outputView, LottoService lottoService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoService = lottoService;
    }

    public void run() {
        Money purchaseMoney = getPurchaseMoney();
        Lottos lottos = purchaseLotto(purchaseMoney);
        printPurchasedLotto(lottos);

        //정답 생성
        LottoWinningNumber answer = getLottoAnswer();

        //결과 출력
        LottoResultCount results = lottos.getResults(answer);
        printResult(results);
        printRevenue(purchaseMoney, results);
    }


    private void printRevenue(Money purchaseMoney, LottoResultCount results) {
        BigDecimal initMoney = purchaseMoney.toBigDecimal();
        BigDecimal totalPrize = results.getTotalPrize();
        BigDecimal revenue = totalPrize
                .divide(initMoney, 4, RoundingMode.HALF_UP)
                .multiply(PERCENT_DECIMAL)
                .setScale(1, RoundingMode.HALF_UP);
        outputView.printRevenue(revenue);

    }

    private void printResult(LottoResultCount results) {
        outputView.printResults(results);
    }

    private Money getPurchaseMoney() {
        return handler.get(() -> {
            int purchaseMoney = inputView.getPurchaseMoney();
            return new Money(purchaseMoney);
        });

    }

    private Lottos purchaseLotto(Money purchaseMoney) {
        return lottoService.purchaseLottos(purchaseMoney);
    }

    private LottoWinningNumber getLottoAnswer() {
        Lotto lotto = getLottoUsingInput();
        return generateLottoAnswer(lotto);
    }

    private LottoWinningNumber generateLottoAnswer(Lotto lotto) {
        return handler.get(() -> {
                    int bonusNumber = inputView.getBonusNumber();
                    return new LottoWinningNumber(lotto, bonusNumber);
                }
        );
    }

    private Lotto getLottoUsingInput() {
        return handler.get(() -> {
                    List<Integer> lottoNumbers = inputView.getLottoNumbers();
                    return new Lotto(lottoNumbers);
                }
        );
    }

    private void printPurchasedLotto(Lottos lottos) {
        outputView.printPurchasedLotto(lottos);
    }
}