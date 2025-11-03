package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.validator.BusinessLogicValueValidator;

public class LottoGameUI {

    private static final String MESSAGE_BONUS_NUMBER = "보너스번호를 입력해주세요.";
    private static final String MESSAGE_WINNING_NUMBERS = "당첨번호를 입력해주세요.";
    private static final String MESSAGE_PURCHASE_AMOUNT = "구입 금액을 입력해주세요";
    private static final String MESSAGE_STATISTICS_HEADER = "\n당첨 통계";
    private static final String MESSAGE_DIVIDER = "---";
    private static final String MESSAGE_PURCHASED_COUNT = "%d개를 구매했습니다.%n";
    private static final String MESSAGE_RATE = "총 수익률은 %.1f%%입니다.%n";

    private static final String RESULT_MATCH_THREE = "3개 일치 (5,000원) - %d개";
    private static final String RESULT_MATCH_FOUR = "4개 일치 (50,000원) - %d개";
    private static final String RESULT_MATCH_FIVE = "5개 일치 (1,500,000원) - %d개";
    private static final String RESULT_MATCH_FIVE_BONUS = "5개 일치, 보너스 볼 일치 (30,000,000원) - %d개";
    private static final String RESULT_MATCH_SIX = "6개 일치 (2,000,000,000원) - %d개";

    public int readBonusNumber() {
        System.out.println(MESSAGE_BONUS_NUMBER);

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
        System.out.println(MESSAGE_WINNING_NUMBERS);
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
        System.out.println(MESSAGE_PURCHASE_AMOUNT);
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
        System.out.printf("\n" + MESSAGE_PURCHASED_COUNT, numOfLottoes);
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
        System.out.println(MESSAGE_STATISTICS_HEADER);
        System.out.println(MESSAGE_DIVIDER);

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

        System.out.println(String.format(RESULT_MATCH_THREE, threeMatch));
        System.out.println(String.format(RESULT_MATCH_FOUR, fourMatch));
        System.out.println(String.format(RESULT_MATCH_FIVE, fiveMatch));
        System.out.println(String.format(RESULT_MATCH_FIVE_BONUS, fiveMatchWithBonus));
        System.out.println(String.format(RESULT_MATCH_SIX, sixMatch));
    }

    public void printOutRate(double rate) {
        System.out.printf(MESSAGE_RATE, rate);
    }
}
