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

    public void showResult(List<LottoResult> lottoResults) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        int threeMatch = 0;
        int fourMatch = 0;
        int fiveMatch = 0;
        int fiveMatchWithBonus = 0;
        int sixMatch = 0;

        for (LottoResult result : lottoResults) {
            if (result.matchCount == 3) threeMatch++;
            else if (result.matchCount == 4) fourMatch++;
            else if (result.matchCount == 5 && result.bonus) fiveMatchWithBonus++;
            else if (result.matchCount == 5) fiveMatch++;
            else if (result.matchCount == 6) sixMatch++;
        }

        System.out.println("3개 일치 (5,000원) - " + threeMatch + "개");
        System.out.println("4개 일치 (50,000원) - " + fourMatch + "개");
        System.out.println("5개 일치 (1,500,000원) - " + fiveMatch + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + fiveMatchWithBonus + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + sixMatch + "개");
    }

    public void printOutRate(double rate) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }
}
