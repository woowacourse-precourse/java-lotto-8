package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoResult;
import lotto.domain.WinningNumbers;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoMachine = new LottoMachine();
    }

    public void run() {
        int purchaseAmount = inputView.readPurchaseAmount();
        List<Lotto> lottos = purchaseLottos(purchaseAmount);

        WinningNumbers winningNumbers = createWinningNumbers();
        LottoResult result = new LottoResult(lottos, winningNumbers);

        outputView.printResult(result, purchaseAmount);
    }

    private List<Lotto> purchaseLottos(int purchaseAmount) {
        List<Lotto> lottos = lottoMachine.generateLottos(purchaseAmount);
        outputView.printPurchasedLottos(lottos);
        return lottos;
    }

    private WinningNumbers createWinningNumbers() {
        List<Integer> numbers = inputView.readWinningNumbers();
        int bonusNumber = readValidBonusNumber(numbers);
        return new WinningNumbers(numbers, bonusNumber);
    }

    private int readValidBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            try {
                int bonusNumber = inputView.readBonusNumber();
                validateBonusNumber(winningNumbers, bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void validateBonusNumber(List<Integer> winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}