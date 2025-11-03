package lotto.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoResultCalculator;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.validator.InputValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;
    private final LottoResultCalculator resultCalculator;

    public LottoGameController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoMachine = new LottoMachine();
        this.resultCalculator = new LottoResultCalculator();
    }

    public void run() {
        // 1. 구입 금액 입력
        int purchaseAmount = askPurchaseAmount();

        // 2. 로또 발행
        List<Lotto> userLottos = lottoMachine.issueLottos(purchaseAmount);
        outputView.printLottoCount(userLottos.size());
        outputView.printLottos(userLottos);

        // 3. 당첨 번호 및 보너스 번호 입력 -> WinningLotto 생성
        WinningLotto winningLotto = askWinningLotto();

        // 4. 당첨 통계 계산
        Map<Rank, Integer> results = resultCalculator.calculateResults(userLottos, winningLotto);

        // 5. 수익률 계산
        double profitRate = resultCalculator.calculateProfitRate(results, purchaseAmount);

        // 6. 결과 출력
        outputView.printStatistics(results);
        outputView.printProfitRate(profitRate);
    }

    private int askPurchaseAmount() {
        while (true) {
            try {
                String input = inputView.readPurchaseAmount();
                InputValidator.validatePurchaseAmount(input);
                // 유효성 검사 통과 시에만 숫자 변환 후 반환
                return Integer.parseInt(input.trim());
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private WinningLotto askWinningLotto() {
        // 1. 당첨 번호 6개를 먼저 입력받음 (성공할 때까지 반복)
        List<Integer> winningNumbers = askWinningNumbers();
        
        // 2. 보너스 번호를 입력받음 (성공할 때까지 반복)
        while (true) {
            try {
                String bonusInput = inputView.readBonusNumber();
                InputValidator.validateBonusNumber(bonusInput);
                int bonusNumber = Integer.parseInt(bonusInput.trim());

                // 3. 도메인 객체(WinningLotto) 생성을 시도
                // (이때 3단계에서 구현한 '보너스 번호 중복' 예외가 발생할 수 있음)
                return new WinningLotto(winningNumbers, bonusNumber);
                
            } catch (IllegalArgumentException e) {
                // (InputValidator 예외 또는 WinningLotto 생성자 예외 모두 잡힘)
                outputView.printError(e.getMessage());
            }
        }
    }

    private List<Integer> askWinningNumbers() {
        while (true) {
            try {
                String input = inputView.readWinningNumbers();
                InputValidator.validateWinningNumbers(input);
                // 유효성 검사 통과 시에만 List<Integer>로 변환 후 반환
                return parseNumbers(input);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private List<Integer> parseNumbers(String input) {
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }
}