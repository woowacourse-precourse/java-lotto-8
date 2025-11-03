package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Application {
    private static final int LOTTO_PRICE = 1000;
    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;

    public static void main(String[] args) {
        int purchaseAmount = readPurchaseAmount();
        System.out.println();
        List<Lotto> lottos = generateLottos(purchaseAmount);
        printLottos(lottos);
        System.out.println();
        Lotto winningLotto = readWinningNumbers();
        System.out.println();
        int bonusNumber = readBonusNumber(winningLotto);
        System.out.println();
        Map<Rank, Integer> result = calculateResult(lottos, winningLotto, bonusNumber);
        printResult(result, purchaseAmount);
    }

    private static int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        while (true) {
            try {
                String input = Console.readLine();
                return validatePurchaseAmount(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int validatePurchaseAmount(String input) {
        int amount = parseAmount(input);
        validatePositive(amount);
        validateUnit(amount);
        return amount;
    }

    private static int parseAmount(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    private static void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 양수여야 합니다.");
        }
    }

    private static void validateUnit(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    private static List<Lotto> generateLottos(int purchaseAmount) {
        int count = purchaseAmount / LOTTO_PRICE;
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(generateLotto());
        }
        return lottos;
    }

    private static Lotto generateLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                MIN_LOTTO_NUMBER, MAX_LOTTO_NUMBER, LOTTO_NUMBER_COUNT
        );
        return new Lotto(numbers);
    }

    private static void printLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            printLotto(lotto);
        }
    }

    private static void printLotto(Lotto lotto) {
        List<Integer> sortedNumbers = new ArrayList<>(lotto.getNumbers());
        Collections.sort(sortedNumbers);
        System.out.println(sortedNumbers);
    }

    private static Lotto readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        while (true) {
            try {
                String input = Console.readLine();
                return parseWinningNumbers(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static Lotto parseWinningNumbers(String input) {
        List<Integer> numbers = parseNumbers(input);
        return new Lotto(numbers);
    }

    private static List<Integer> parseNumbers(String input) {
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
    }

    private static int readBonusNumber(Lotto winningLotto) {
        System.out.println("보너스 번호를 입력해 주세요.");
        while (true) {
            try {
                String input = Console.readLine();
                return validateBonusNumber(input, winningLotto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int validateBonusNumber(String input, Lotto winningLotto) {
        int bonusNumber = parseBonusNumber(input);
        validateBonusRange(bonusNumber);
        validateBonusDuplicate(bonusNumber, winningLotto);
        return bonusNumber;
    }

    private static int parseBonusNumber(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }
    }

    private static void validateBonusRange(int bonusNumber) {
        if (bonusNumber < MIN_LOTTO_NUMBER || bonusNumber > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private static void validateBonusDuplicate(int bonusNumber, Lotto winningLotto) {
        if (winningLotto.getNumbers().contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private static Map<Rank, Integer> calculateResult(List<Lotto> lottos, Lotto winningLotto, int bonusNumber) {
        Map<Rank, Integer> result = initializeResult();
        for (Lotto lotto : lottos) {
            Rank rank = calculateRank(lotto, winningLotto, bonusNumber);
            updateResult(result, rank);
        }
        return result;
    }

    private static Map<Rank, Integer> initializeResult() {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            result.put(rank, 0);
        }
        return result;
    }

    private static Rank calculateRank(Lotto lotto, Lotto winningLotto, int bonusNumber) {
        int matchCount = lotto.countMatch(winningLotto);
        boolean bonusMatch = lotto.contains(bonusNumber);
        return Rank.valueOf(matchCount, bonusMatch);
    }

    private static void updateResult(Map<Rank, Integer> result, Rank rank) {
        result.put(rank, result.get(rank) + 1);
    }

    private static void printResult(Map<Rank, Integer> result, int purchaseAmount) {
        System.out.println("당첨 통계");
        System.out.println("---");
        printRankStatistics(result);
        printProfitRate(result, purchaseAmount);
    }

    private static void printRankStatistics(Map<Rank, Integer> result) {
        for (Rank rank : Rank.values()) {
            if (rank.isWinning()) {
                printRankResult(rank, result.get(rank));
            }
        }
    }

    private static void printRankResult(Rank rank, int count) {
        System.out.println(rank.getDescription() + " (" 
                + formatPrize(rank.getPrize()) + "원) - " + count + "개");
    }

    private static String formatPrize(int prize) {
        return String.format("%,d", prize);
    }

    private static void printProfitRate(Map<Rank, Integer> result, int purchaseAmount) {
        double profitRate = calculateProfitRate(result, purchaseAmount);
        System.out.println("총 수익률은 " + String.format("%.1f", profitRate) + "%입니다.");
    }

    private static double calculateProfitRate(Map<Rank, Integer> result, int purchaseAmount) {
        long totalPrize = calculateTotalPrize(result);
        return (double) totalPrize / purchaseAmount * 100;
    }

    private static long calculateTotalPrize(Map<Rank, Integer> result) {
        long total = 0;
        for (Rank rank : Rank.values()) {
            total += (long) rank.getPrize() * result.get(rank);
        }
        return total;
    }
}
