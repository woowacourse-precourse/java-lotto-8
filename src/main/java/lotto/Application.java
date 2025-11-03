package lotto;

import java.util.List;
import lotto.domain.WinningNumbers;
import lotto.presentation.Input;
import lotto.presentation.Output;

public class Application {
    public static void main(String[] args) {
        try {
            long amount = Input.inputAmount();
            List<Lotto> lottos = Lotto.createLottosByInputAmount(amount);
            Output.printLottos(lottos);
            WinningNumbers winningNumbers = Input.inputWinningNumbers();
            var results = Lotto.summarizeResults(winningNumbers, lottos);
            Output.printResult(results);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
