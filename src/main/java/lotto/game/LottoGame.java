package lotto.game;

import lotto.Lotto;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoValidator;
import lotto.view.InputView;
import lotto.domain.LottoResult;
import lotto.view.OutputView;

import java.util.List;

public class LottoGame {

    public void run() {
        // 입력
        int purchaseAmount = readValidPurchaseAmount();
        List<Integer> winningNumbers = readValidWinningNumbers();
        int bonusNumber = readValidBonusNumber(winningNumbers);

        // 로또 발급
        List<Lotto> purchasedLottos = LottoGenerator.generateLottos(purchaseAmount);

        LottoResult lottoResult = new LottoResult(purchasedLottos, winningNumbers, bonusNumber);

        OutputView.printPurchasedLottos(purchasedLottos);
        OutputView.printWinningStatistics(lottoResult);
        OutputView.printProfitRate(lottoResult, purchaseAmount);
    }

    // --- 1. 구입 금액 재시도 로직 ---
    private int readValidPurchaseAmount() {
        while (true) { // indent 1
            String input = InputView.readPurchaseAmount(); // indent 2
            if (tryValidatePurchaseAmount(input)) { // indent 2
                return Integer.parseInt(input.trim()); // 검증이 끝났으므로 변환
            }
        }
    }

    private boolean tryValidatePurchaseAmount(String input) {
        try { // indent 1
            LottoValidator.validatePurchaseAmount(input); // indent 2
            return true; // 성공
        } catch (IllegalArgumentException e) { // indent 1
            System.out.println(e.getMessage()); // [ERROR] 출력
            return false; // 실패 (재시도)
        }
    }

    // --- 2. 당첨 번호 재시도 로직 ---
    private List<Integer> readValidWinningNumbers() {
        while (true) { // indent 1
            String input = InputView.readWinningNumbers(); // indent 2
            if (tryValidateWinningNumbers(input)) { // indent 2
                // 검증을 통과했으므로, 실제 변환 로직을 다시 호출
                return LottoValidator.validateWinningNumbers(input);
            }
        }
    }

    private boolean tryValidateWinningNumbers(String input) {
        try { // indent 1
            LottoValidator.validateWinningNumbers(input); // indent 2
            return true;
        } catch (IllegalArgumentException e) { // indent 1
            System.out.println(e.getMessage());
            return false;
        }
    }

    // --- 3. 보너스 번호 재시도 로직 ---
    private int readValidBonusNumber(List<Integer> winningNumbers) {
        while (true) { // indent 1
            String input = InputView.readBonusNumber(); // indent 2
            if (tryValidateBonusNumber(input, winningNumbers)) { // indent 2
                return Integer.parseInt(input.trim());
            }
        }
    }

    private boolean tryValidateBonusNumber(String input, List<Integer> winningNumbers) {
        try { // indent 1
            // 당첨 번호와 중복 검사를 위해 winningNumbers를 전달
            LottoValidator.validateBonusNumber(input, winningNumbers); // indent 2
            return true;
        } catch (IllegalArgumentException e) { // indent 1
            System.out.println(e.getMessage());
            return false;
        }
    }
}