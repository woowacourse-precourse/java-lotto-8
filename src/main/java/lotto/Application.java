package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        int purchaseAmount = readPurchaseAmount();
        List<Lotto> lottos = generateLottos(purchaseAmount);
        System.out.println(purchaseAmount + "개를 구매했습니다.");
        printLottos(lottos);
        List<Integer> userInputLottoNumbers = readLottoNumber();
        int bonusNumber = readBonusNumber(userInputLottoNumbers);
        Lotto userLotto = new Lotto(userInputLottoNumbers);

        WinLottery winLottery = new WinLottery();
        winLottery.calculate(lottos, userLotto, bonusNumber);
        int totalPrize = winLottery.getTotalPrize();
        double profitRate = winLottery.getProfitRate(purchaseAmount * 1000);

        ResultView.printResult(winLottery.winCalculate, profitRate);
    }

    static void printLottos(List<Lotto> lottos) {
        for (Lotto l : lottos) {
            System.out.println(l.getLottoNumbersToString());
        }
        System.out.println();
    }

    private static List<Lotto> generateLottos(int amount) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            lottos.add(new Lotto());
        }
        return lottos;
    }

    private static int readPurchaseAmount() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String purchaseAmountInput = Console.readLine();
                int amount = Validation.validateAmount(purchaseAmountInput);
                System.out.println();
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static List<Integer> readLottoNumber() {
        while (true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요.");
                String userLottoNumbers = Console.readLine();
                List<Integer> userNumbers = Validation.validateUserNumbers(userLottoNumbers);
                System.out.println();
                return userNumbers;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int readBonusNumber(List<Integer> userNumbers) {
        while (true) {
            try {
                System.out.println("보너스 번호를 입력해 주세요.");
                String userBonusNumber = Console.readLine();
                int bonusNumber = Validation.validateBonusNumber(userBonusNumber, userNumbers);
                System.out.println();
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
