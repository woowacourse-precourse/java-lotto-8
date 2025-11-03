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

}
