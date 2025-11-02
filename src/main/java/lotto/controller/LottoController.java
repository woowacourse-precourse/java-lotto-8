package lotto.controller;

import lotto.domain.*;
import lotto.utils.AmountValidator;
import lotto.utils.LottoGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        int purchaseAmount = getPurchaseAmount();
        int count = purchaseAmount / LottoRule.LOTTO_PRICE.getValue();

        List<Lotto> lottos = purchaseLottos(count);
        WinningNumbers winningNumbers = getWinningNumbers();
        WinningLotto winningLotto = getBonusNumber(winningNumbers);

        LottoResult result = LottoResult.calculate(lottos, winningLotto);
        outputView.printWinningStatistics(result);
    }

    private List<Lotto> purchaseLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            Lotto lotto = Lotto.of(LottoGenerator.generate());
            lottos.add(lotto);
        }

        outputView.printPurchaseLotto(count, lottos);
        return lottos;
    }

    private int getPurchaseAmount() {
        while (true) {
            try {
                String input = inputView.readInput("구입금액을 입력해 주세요.");
                int amount = inputView.parseNumber(input);
                AmountValidator.validate(amount);
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningNumbers getWinningNumbers() {
        while (true) {
            try {
                String input = inputView.readInput("당첨 번호를 입력해 주세요.");
                List<Integer> numbers = inputView.parseNumbers(input);
                return WinningNumbers.of(numbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningLotto getBonusNumber(WinningNumbers winningNumbers) {
        while (true) {
            try {
                String input = inputView.readInput("보너스 번호를 입력해 주세요.");
                int bonusNumber = inputView.parseNumber(input);
                return WinningLotto.of(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}