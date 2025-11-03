package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.util.Validator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoService lottoService = new LottoService();

    public void run() {
        int purchaseAmount = readPurchaseAmountSafely();

        List<Lotto> lottos = lottoService.issueLottos(purchaseAmount);
        outputView.printLottos(lottos);

        WinningLotto winningLotto = readWinningLottoSafely();

        lottoService.setIssuedLottos(lottos);
        List<Rank> results = lottoService.calculateResults(winningLotto);
        Map<Rank, Integer> statistics = aggregateResults(results);
        double yield = lottoService.calculateYield(statistics, purchaseAmount);

        outputView.printStatistics(statistics, yield);
    }

    private int readPurchaseAmountSafely() {
        while (true) {
            try {
                return inputView.readPurchaseAmount();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningLotto readWinningLottoSafely() {
        List<Integer> winningNumbers = readWinningNumbersSafely();
        int bonusNumber = readBonusNumberSafely(winningNumbers);
        return new WinningLotto(winningNumbers, bonusNumber);
    }

    private List<Integer> readWinningNumbersSafely() {
        while (true) {
            try {
                return inputView.readWinningNumbers();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int readBonusNumberSafely(List<Integer> winningNumbers) {
        while (true) {
            try {
                int bonusNumber = inputView.readBonusNumber();
                Validator.validateBonusNumber(winningNumbers, bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private Map<Rank, Integer> aggregateResults(List<Rank> results) {
        return results.stream()
                .collect(Collectors.toMap(rank -> rank, rank -> 1, Integer::sum));
    }
}
