package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;
import java.util.Set;

public class Application {

    public static void main(String[] args) {
        int purchaseAmount = readPurchaseAmount();
        List<Integer> userInputLottoNumbers = readLottoNumber();
        int bonusNumber = readBonusNumber(userInputLottoNumbers);
        System.out.println(userInputLottoNumbers);
    }

    private static int readPurchaseAmount() {
        while (true) {
            try {
                System.out.println("구입 금액을 입력해 주세요.");
                String purchaseAmountInput = Console.readLine();
                int amount = Validation.validateAmount(purchaseAmountInput);
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static List<Integer> readLottoNumber() {
        while (true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요");
                String userLottoNumbers = Console.readLine();
                List<Integer> userNumbers = Validation.validateUserNumbers(userLottoNumbers);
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
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
