package lotto.controller;

import lotto.Lotto;
import lotto.domain.LottoResult;
import lotto.util.InputValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class LottoController {

    public void run() {
        int amount = readValidAmount();
        int count = amount / 1000;

        List<Lotto> lottos = createLottos(count);

        OutputView.printPurchaseCount(count);
        OutputView.printLottos(lottos);

        Lotto winningLotto = readWinningLotto();
        int bonusNumber = readBonusNumber(winningLotto);

        calculateResult(lottos, winningLotto, bonusNumber, amount);
    }

    public int readValidAmount() {
        while (true) {
            try {
                int amount = InputView.readAmount();
                InputValidator.validateInputAmount(amount);
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private Lotto readWinningLotto() {
        while (true) {
            try {
                List<Integer> numbers = InputView.readWinningNumbers();
                InputValidator.validateWinningNumbers(numbers);
                return new Lotto(numbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int readBonusNumber(Lotto winningLotto) {
        while (true) {
            try {
                int bonusNumber = InputView.readBonusNumber();
                InputValidator.validateBonusNumber(bonusNumber, winningLotto);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public List<Lotto> createLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(Lotto.createRandomLotto());
        }
        return lottos;
    }

    private void calculateResult(List<Lotto> lottos, Lotto winningLotto, int bonusNumber, int amount) {
        LottoResult lottoResult = new LottoResult(lottos, winningLotto, bonusNumber);
        OutputView.printStatistics(lottoResult);

        long totalPrize = lottoResult.calculateTotalPrize();
        double profitRate = ((double) totalPrize / amount) * 100;
        OutputView.printRate(profitRate);
    }
}
