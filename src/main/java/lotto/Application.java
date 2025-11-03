package lotto;

import lotto.model.Lotto;
import lotto.model.LottoFactory;
import lotto.model.LottoResult;
import lotto.model.WinningLotto;
import lotto.view.InputView;
import lotto.view.ResultView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        InputView inputView = new InputView();
        ResultView resultView = new ResultView();
        LottoFactory lottoFactory = new LottoFactory();

        // [1] 구입 금액 입력 (유효할 때까지 반복)
        int purchaseAmount = readPurchaseAmount(inputView);
        int ticketCount = purchaseAmount / 1000;

        // [2] 로또 발행
        List<Lotto> lottos = lottoFactory.createMultipleLottos(ticketCount);
        System.out.println();
        resultView.printPurchasedLottos(lottos);

        // [3] 당첨 번호 입력 (유효할 때까지 반복)
        List<Integer> winningNumbers = readWinningNumbers(inputView);

        // [4] 보너스 번호 입력 (유효할 때까지 반복)
        int bonusNumber = readBonusNumber(inputView, winningNumbers);

        // [5] 결과 계산 및 출력
        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);
        LottoResult lottoResult = new LottoResult(lottos, winningLotto, purchaseAmount);
        resultView.printResult(lottoResult);
    }

    // ---- 예외 발생 시 해당 입력만 다시 받는 구조 ----

    private static int readPurchaseAmount(InputView inputView) {
        while (true) {
            try {
                return inputView.readPurchaseAmount();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static List<Integer> readWinningNumbers(InputView inputView) {
        while (true) {
            try {
                return inputView.readWinningNumbers();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int readBonusNumber(InputView inputView, List<Integer> winningNumbers) {
        while (true) {
            try {
                return inputView.readBonusNumber(winningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
