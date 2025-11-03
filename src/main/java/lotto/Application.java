package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        int purchaseAmount = readPurchaseAmount();
        List<Integer> userInputLottoNumbers = readLottoNumber();
        int bonusNumber = readBonusNumber(userInputLottoNumbers);
        Lotto userLotto = new Lotto(userInputLottoNumbers);
        List<Lotto> lottos = generateLottos(purchaseAmount);
        System.out.println(purchaseAmount + "개를 구매했습니다.");
        printLottos(lottos);
    }


    static void printLottos(List<Lotto> lottos) {
        for (Lotto l : lottos) {
            System.out.println(l.getLottoNumbersToString());
        }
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
                System.out.println("\n당첨 번호를 입력해 주세요");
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
                System.out.println("\n보너스 번호를 입력해 주세요.");
                String userBonusNumber = Console.readLine();
                int bonusNumber = Validation.validateBonusNumber(userBonusNumber, userNumbers);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
