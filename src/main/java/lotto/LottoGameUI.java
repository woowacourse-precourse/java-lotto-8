package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.validator.BusinessLogicValueValidator;

public class LottoGameUI {
    public int readBonusNumber() {
        System.out.println("보너스번호를 입력해주세요.");

        while (true) {
            try {
                String rawBonusNumber = Console.readLine();
                int bonusNumber = NumberParser.parseNumber(rawBonusNumber);
                BusinessLogicValueValidator.validateRangeOf(bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public List<Integer> readWinningNumbers() {
        System.out.println("당첨번호를 입력해주세요.");
        while (true) {
            try {
                String rawWinningNumbers = Console.readLine();
                List<Integer> winningNumbers = NumberParser.parseNumbers(rawWinningNumbers);
                BusinessLogicValueValidator.validate(winningNumbers);
                return winningNumbers;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public int readPurchaseAmount() {
        System.out.println("구입 금액을 입력해주세요");
        while (true) {
            try {
                String rawPurchaseAmount = Console.readLine();
                int purchaseAmount = NumberParser.parseNumber(rawPurchaseAmount);
                BusinessLogicValueValidator.validatePurchaseAmount(purchaseAmount);
                return purchaseAmount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void printOutLottoes(int numOfLottoes, List<Lotto> lottoes) {
        System.out.println("\n" + numOfLottoes + "개를 구매했습니다.");
        for (Lotto lotto : lottoes) {
            printOutLotto(lotto);
        }
    }

    public void printOutLotto(Lotto lotto) {
        String joinedNumbers = String.join(", ",
                lotto.getNumbers().stream()
                        .map(String::valueOf)
                        .toList()
        );
        System.out.println("[" + joinedNumbers + "]");
    }
}
