package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Application {

    private static final String ERROR_PREFIX = "[ERROR] ";
    private static final String ERROR_WINNING = ERROR_PREFIX + "당첨 번호는 1~45 사이 중복 없는 6개의 정수여야 합니다.";
    private static final String ERROR_BONUS = ERROR_PREFIX + "보너스 번호는 1~45 범위의 정수이며 당첨 번호와 중복될 수 없습니다.";
    private static final int MIN_NUM = 1;
    private static final int MAX_NUM = 45;
    private static final int PICK_COUNT = 6;
    private static long lastTotalPrize = 0L;


    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("구입금액을 입력해 주세요.");
        String amountStr = Console.readLine();

        int amount = validatePurchaseAmount(amountStr);
        int count = amount/1000;
        System.out.printf("%d개를 구매했습니다.\n", count);

        //로또 객체 생성 후 구매한 로또 번호 출력하기
        List<Lotto> tickets = generateTickets(count);   // 발행
        printTickets(tickets);

        List<Integer> winning = readWinningNumbers();   // 재입력 루프 포함
        int bonus = readBonusNumber(winning);

        int[] counts = tallyResults(tickets, winning, bonus);
        printStats(counts, amount);



    }

    public static int validatePurchaseAmount(String input) {
        if (input == null) {
        throw new IllegalArgumentException("[ERROR] 로또 구매 금액은 1000원 단위의 정수여야 합니다.");
        }
        String trimmed = input.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 로또 구매 금액은 1000원 단위의 정수여야 합니다.");
        }
        int amount;
        try {
            amount = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 로또 구매 금액은 1000원 단위의 정수여야 합니다.");
        }

        if (amount < 1000) {
            throw new IllegalArgumentException("[ERROR] 로또 구매 금액은 1000원 단위의 정수여야 합니다.");
        }
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구매 금액은 1000원 단위의 정수여야 합니다.");
        }
        return amount;

    }

    static List<Integer> readWinningNumbers() {
        while (true) {
            System.out.println("당첨 번호를 입력해 주세요.");
            String line = Console.readLine();
            try {
                return validateWinningNumbers(line);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }


    static List<Integer> validateWinningNumbers(String input) {
        if (input == null) {
            throw new IllegalArgumentException(ERROR_WINNING);
        }
        String trimmed = input.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(ERROR_WINNING);
        }

        String[] tokens = trimmed.split(",");
        if (tokens.length != PICK_COUNT) {
            throw new IllegalArgumentException(ERROR_WINNING);
        }

        List<Integer> numbers = new ArrayList<>(PICK_COUNT);
        for (String token : tokens) {
            String t = token.trim();
            if (t.isEmpty()) {
                throw new IllegalArgumentException(ERROR_WINNING);
            }
            final int n;
            try {
                n = Integer.parseInt(t);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(ERROR_WINNING);
            }
            if (n < MIN_NUM || n > MAX_NUM) {
                throw new IllegalArgumentException(ERROR_WINNING);
            }
            numbers.add(n);
        }

        if (new HashSet<>(numbers).size() != PICK_COUNT) {
            throw new IllegalArgumentException(ERROR_WINNING);
        }

        Collections.sort(numbers);
        return numbers;
    }


    static int readBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            System.out.println("보너스 번호를 입력해 주세요.");
            String line = Console.readLine();
            try {
                return validateBonusNumber(line, winningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static int validateBonusNumber(String input, List<Integer> winningNumbers) {
        if (input == null) {
            throw new IllegalArgumentException(ERROR_BONUS);
        }
        String trimmed = input.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(ERROR_BONUS);
        }

        final int bonus;
        try {
            bonus = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_BONUS);
        }

        if (bonus < MIN_NUM || bonus > MAX_NUM) {
            throw new IllegalArgumentException(ERROR_BONUS);
        }
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException(ERROR_BONUS);
        }
        return bonus;
    }

    static List<Lotto> generateTickets(int count) {
        List<Lotto> tickets = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            tickets.add(generateTicket());
        }
        return tickets;
    }

    static Lotto generateTicket() {
        List<Integer> nums = new ArrayList<>(
                Randoms.pickUniqueNumbersInRange(MIN_NUM, MAX_NUM, PICK_COUNT)
        );
        Collections.sort(nums);
        return new Lotto(nums);
    }

    static void printTickets(List<Lotto> tickets) {
        for (Lotto t : tickets) {
            System.out.println(t.numbers());
        }
    }

    public enum Rank {
        FIRST(6, false, 2_000_000_000L, "6개 일치 (2,000,000,000원)"),
        SECOND(5, true,     30_000_000L, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
        THIRD(5, false,     1_500_000L,  "5개 일치 (1,500,000원)"),
        FOURTH(4, false,        50_000L, "4개 일치 (50,000원)"),
        FIFTH(3, false,         5_000L,  "3개 일치 (5,000원)"),
        MISS(0, false,               0L, "");

        private final int matches;
        private final boolean needBonus;
        private final long prize;
        private final String label;

        Rank(int matches, boolean needBonus, long prize, String label) {
            this.matches = matches; this.needBonus = needBonus;
            this.prize = prize; this.label = label;
        }
        public long prize() { return prize; }
        public String label() { return label; }

        public static Rank from(int matchCount, boolean bonusMatched) {
            if (matchCount == 6) return FIRST;
            if (matchCount == 5 && bonusMatched) return SECOND;
            if (matchCount == 5) return THIRD;
            if (matchCount == 4) return FOURTH;
            if (matchCount == 3) return FIFTH;
            return MISS;
        }
    }

    static int[] tallyResults(java.util.List<Lotto> tickets,
                              java.util.List<Integer> winning, int bonus) {
        java.util.Set<Integer> win = new java.util.HashSet<>(winning);
        int[] counts = new int[5];
        long totalPrize = 0;

        for (Lotto t : tickets) {
            int match = 0;
            for (int n : t.numbers()) if (win.contains(n)) match++;
            boolean bonusMatch = t.numbers().contains(bonus);
            Rank r = Rank.from(match, bonusMatch);
            if (r == Rank.MISS) continue;
            int idx = indexByRank(r);
            if (idx >= 0) {
                counts[idx]++;
                totalPrize += r.prize();
            }
            totalPrize += r.prize();
        }
        lastTotalPrize = totalPrize;
        return counts;
    }

    static int indexByRank(Rank r) {
        if (r == Rank.FIFTH) return 0;
        if (r == Rank.FOURTH) return 1;
        if (r == Rank.THIRD) return 2;
        if (r == Rank.SECOND) return 3;
        if (r == Rank.FIRST) return 4;
        return -1; // MISS
    }


    static void printStats(int[] counts, long purchase) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - " + counts[0] + "개");
        System.out.println("4개 일치 (50,000원) - " + counts[1] + "개");
        System.out.println("5개 일치 (1,500,000원) - " + counts[2] + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + counts[3] + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + counts[4] + "개");

        double yield = 0.0;
        if (purchase > 0) {
            yield = (lastTotalPrize * 100.0) / purchase;
        }
        System.out.printf("총 수익률은 %.1f%%입니다.%n", Math.round(yield * 10) / 10.0);
    }


}
