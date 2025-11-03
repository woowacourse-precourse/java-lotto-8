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
        int money = 0;
        List<Integer> winningNumbers = null;
        int bonusNumber = 0;

        /// 구입 금액 입력
        while (true) {
            try {
                String input = IoHandler.readMoney();
                money = LottoValidator.validateMoney(input);
                break;
            } catch (IllegalArgumentException e) {
                handleInputError(e);
            }
        }

        List<Lotto> publishedLottos = LottoMachine.publishLottos(money);
        IoHandler.printLotto(publishedLottos.size(), publishedLottos);

        /// 당첨 번호 입력
        while(true){
            try {
                String inputWinningNumbers = IoHandler.readWinningNumbers();
                winningNumbers = LottoValidator.validateWinningNumbers(inputWinningNumbers);
                break;
            } catch (IllegalArgumentException e) {
                handleInputError(e);
            }
        }

        /// 보너스 번호 입력
        while(true){
            try {
                String input = IoHandler.readBonusWinningNumber();
                bonusNumber = LottoValidator.validateBonusNumber(input, winningNumbers);
                break;
            } catch (IllegalArgumentException e) {
                handleInputError(e);
            }
        }

        LottoResult result = new LottoResult(publishedLottos, winningNumbers, bonusNumber);
        result.calculateProfit(money);
    }
}
