package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoResult;
import lotto.validation.PurchaseValidator;
import lotto.validation.WinningNumberValidator;
import lotto.view.InputView;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LottoService {

    // 구입 금액 입력 및 검증
    public int inputPurchaseAmount() {
        while (true) {
            try {
                String input = InputView.inputPurchaseAmount();
                PurchaseValidator.validate(input);
                return Integer.parseInt(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // 구입 금액에 해당하는 개수만큼 로또 발행
    public List<Lotto> createLottos(int purchaseAmount) {
        return LottoMachine.generateLottos(purchaseAmount);
    }

    // 당첨 번호 입력 및 검증
    public List<Integer> inputWinningNumbers() {
        while (true) {
            try {
                String input = InputView.inputWinningNumbers();
                List<Integer> numbers = Arrays.stream(input.split(","))
                        .map(String::trim)
                        .map(Integer::parseInt)
                        .collect(Collectors.toList());

                WinningNumberValidator.validateWinningNumbers(numbers);
                return numbers;

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // 보너스 번호 입력 및 검증
    public int inputBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            try {
                String input = InputView.inputBonusNumber();
                int bonus = Integer.parseInt(input);
                WinningNumberValidator.validateBonusNumber(bonus, winningNumbers);
                return bonus;

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // 당첨 결과 계산
    public LottoResult calculateResult(List<Lotto> lottos, List<Integer> winningNumbers, int bonusNumber) {
        return new LottoResult(lottos, winningNumbers, bonusNumber);
    }


}
