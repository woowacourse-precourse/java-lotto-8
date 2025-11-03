package lotto;

import java.util.List;

public class Application {
    private static final int MAX_ERROR = 3;
    private static int errorCounts = 0;

    private static void handleInputError(IllegalArgumentException e) {
        errorCounts++;
        System.out.println(e.getMessage());

        if (errorCounts >= MAX_ERROR) {
            System.out.println("[ERROR] 입력 오류가 3회 발생하여 프로그램을 종료합니다.");
            throw e;
        }
    }

    public static void main(String[] args) {
        int money = inputMoney();
        List<Lotto> publishedLottos = LottoMachine.publishLottos(money);
        IoHandler.printLotto(publishedLottos.size(), publishedLottos);

        List<Integer> winningNumbers = inputWinningNumbers();
        int bonusNumber = inputBonusNumber(winningNumbers);

        LottoResult result = new LottoResult(publishedLottos, winningNumbers, bonusNumber);
        result.calculateProfit(money);
        IoHandler.printStatistics(result);
    }

    private static int inputMoney() {
        while (true) {
            try {
                String input = IoHandler.readMoney();
                return LottoValidator.validateMoney(input);
            } catch (IllegalArgumentException e) {
                handleInputError(e);
            }
        }
    }

    private static List<Integer> inputWinningNumbers() {
        while (true) {
            try {
                String input = IoHandler.readWinningNumbers();
                return LottoValidator.validateWinningNumbers(input);
            } catch (IllegalArgumentException e) {
                handleInputError(e);
            }
        }
    }

    private static int inputBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            try {
                String input = IoHandler.readBonusWinningNumber();
                return LottoValidator.validateBonusNumber(input, winningNumbers);
            } catch (IllegalArgumentException e) {
                handleInputError(e);
            }
        }
    }
}
