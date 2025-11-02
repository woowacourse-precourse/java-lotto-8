package lotto.controller;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.model.Lotto;
import lotto.model.LottoResult;
import lotto.view.InputView;
import lotto.view.OutputView;
import lotto.validator.LottoValidator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void run() {
        try {
            // 사용자로부터 금액 입력 및 검증
            String amountInput = inputView.readAmount();
            LottoValidator.validateAmount(amountInput);
            int amount = Integer.parseInt(amountInput);
            int count = amount / 1000;

            // 로또 생성
            List<Lotto> lottoList = generateLottos(count);
            outputView.printPurchaseCount(count);

            // 생성된 로또 번호 출력
            List<List<Integer>> lottoNumbers = new ArrayList<>();
            for (Lotto lotto : lottoList) {
                lottoNumbers.add(lotto.getNumbers());
            }
            outputView.printLottos(lottoNumbers);

            // 당첨 번호 및 보너스 번호 입력과 검증
            String winningInput = inputView.readWinningNumbers();
            List<Integer> winningNumbers = LottoValidator.validateWinningNumbers(winningInput);

            String bonusInput = inputView.readBonusNumber();
            int bonusNumber = LottoValidator.validateBonusNumber(bonusInput, winningNumbers);

            // 당첨 결과 계산
            LottoResult result = new LottoResult();
            lottoList.forEach(lotto -> result.addResult(lotto, winningNumbers, bonusNumber));

            double yield = (double) result.calculateTotalPrize() / amount * 100;

            // 결과 출력
            outputView.printStatistics(result.getRankCount(), yield);

        } catch (IllegalArgumentException e) {
            // 예외 발생 시 에러 메시지 출력
            outputView.printError(e.getMessage());
        }
    }

    // 랜덤으로 로또 번호 생성
    private List<Lotto> generateLottos(int count) {
        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            List<Integer> numbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
            Collections.sort(numbers);
            lottoList.add(new Lotto(numbers));
        }
        return lottoList;
    }
}
