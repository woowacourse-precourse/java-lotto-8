package lotto;

import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningNumbers;
import lotto.service.LottoMachine;
import lotto.service.LottoResult;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        LottoGame game = new LottoGame();
        game.run();
    }

    static class LottoGame {
        private final LottoMachine machine = new LottoMachine();

        /**
         * 로또 게임의 전체 실행 흐름을 관리한다.
         * 1. 구입 금액 입력
         * 2. 로또 발행
         * 3. 당첨 번호 입력
         * 4. 보너스 번호 입력
         * 5. 당첨 결과 출력
         */
        public void run() {
            PurchaseAmount amount = inputPurchaseAmount();
            List<Lotto> lottos = issueLottos(amount);
            WinningNumbers winningNumbers = inputWinningNumbers();
            BonusNumber bonusNumber = inputBonusNumber(winningNumbers);
            printResult(lottos, winningNumbers, bonusNumber, amount);
        }

        // 구입 금액을 입력받는다.
        private PurchaseAmount inputPurchaseAmount() {
            return InputView.readPurchaseAmount();
        }

        // 로또를 발행하고 결과를 출력한다.
        private List<Lotto> issueLottos(PurchaseAmount amount) {
            List<Lotto> lottos = machine.generate(amount);
            OutputView.printPurchaseCount(amount.getLottoCount());
            OutputView.printLottos(lottos);
            return lottos;
        }

        // 당첨 번호를 입력받는다.
        private WinningNumbers inputWinningNumbers() {
            return InputView.readWinningNumbers();
        }

        // 보너스 번호를 입력받는다.
        private BonusNumber inputBonusNumber(WinningNumbers winningNumbers) {
            return InputView.readBonusNumber(winningNumbers);
        }

        // 당첨 통계와 수익률을 계산하여 출력한다.
        private void printResult(List<Lotto> lottos, WinningNumbers winningNumbers, BonusNumber bonusNumber, PurchaseAmount amount) {
            LottoResult result = new LottoResult(lottos, winningNumbers, bonusNumber);
            OutputView.printWinningStatistics(result.getStatistics());
            OutputView.printProfitRate(result.calculateProfitRate(amount));
        }
    }
}
