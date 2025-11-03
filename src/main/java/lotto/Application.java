package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Application {
    public static void main(String[] args) {
        LottoMachine lottoMachine = new LottoMachine();
        OutputView outputView = new OutputView();
        LottoResult lottoResult = new LottoResult();

        List<Lotto> lottos;
        int money;
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String inputMoney = Console.readLine();
                money = parseNumber(inputMoney);

                lottos = lottoMachine.purchaseLottos(money);

                outputView.printPurchaseCount(lottos.size());
                outputView.printLottos(lottos);
                break;
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }

        Lotto winningLotto;
        while (true) {
            try {
                System.out.println("\n당첨 번호를 입력해 주세요.");
                String inputWinningNumbers = Console.readLine();
                List<Integer> numbers = parseWinningNumbers(inputWinningNumbers);
                winningLotto = new Lotto(numbers);
                break;
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }

        int bonusNumber;
        while (true) {
            try {
                System.out.println("\n보너스 번호를 입력해 주세요.");
                String inputBonusNumber = Console.readLine();
                bonusNumber = parseNumber(inputBonusNumber);
                validateBonusNumber(winningLotto, bonusNumber);
                break;
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }

        for (Lotto lotto : lottos) {
            int matchCount = calculateMatchCount(lotto, winningLotto);
            boolean bonusMatch = lotto.getNumbers().contains(bonusNumber);

            Rank rank = Rank.determineRank(matchCount, bonusMatch);
            lottoResult.addResult(rank);
        }

        outputView.printStatistics(lottoResult);
        double rateOfReturn = lottoResult.calculateRateOfReturn(money);
        outputView.printRateOfReturn(rateOfReturn);
    }

    private static List<Integer> parseWinningNumbers(String input) {
        try {
            return Stream.of(input.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
    }

    private static int parseNumber(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

    private static void validateBonusNumber(Lotto winningLotto, int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (winningLotto.getNumbers().contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private static int calculateMatchCount(Lotto userLotto, Lotto winningLotto) {
        return (int) userLotto.getNumbers().stream()
            .filter(winningLotto.getNumbers()::contains)
            .count();
    }
}