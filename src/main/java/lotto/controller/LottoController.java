package lotto.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Set;
import lotto.LottoMachine;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine machine;

    public LottoController() {
        this.inputView = new InputView(new BufferedReader(new InputStreamReader(System.in)));
        this.outputView = new OutputView();
        this.machine = new LottoMachine();
    }

    public void run()  {
        try {
            int amount = inputView.readLottoAmount();
            List<Lotto> lottos = machine.issueLotto(amount);
            outputView.printPurchasedLottos(amount, lottos);

            Set<Integer> winningNumbers = inputView.readWinningNumbers();
            int bonusNumber = inputView.readBonusNumber(winningNumbers);

            LottoResult result = machine.checkLotto(lottos, winningNumbers, bonusNumber);
            outputView.printLottoResult(result, amount);
        } catch (IOException e) {
            System.out.println("[ERROR] 입출력 중 문제가 발생했습니다.");
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

    }
}
