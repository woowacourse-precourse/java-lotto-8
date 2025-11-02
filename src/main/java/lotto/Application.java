package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.*;

/**
 * Lotto Application
 * - 사용자 입력을 받아 로또를 발행하고, 당첨 결과 및 수익률을 계산하는 프로그램
 * - 외부 라이브러리 사용 금지, mission-utils API만 사용 가능
 */
public class Application {
    private static final int LOTTO_PRICE = 1000;

    public static void main(String[] args) {
        try {
            // 구입 금액 입력
            System.out.println("구입금액을 입력해 주세요.");
            int amount = Integer.parseInt(Console.readLine());
            validatePurchaseAmount(amount);

            // 로또 발행
            int ticketCount = amount / LOTTO_PRICE;
            System.out.println(ticketCount + "개를 구매했습니다.");
            List<Lotto> tickets = generateLottoTickets(ticketCount);
            tickets.forEach(ticket -> System.out.println(ticket.getNumbers()));

            // 당첨 번호 입력
            System.out.println("\n당첨 번호를 입력해 주세요.");
            List<Integer> winningNumbers = parseNumbers(Console.readLine());
            Lotto winningLotto = new Lotto(winningNumbers);

            // 보너스 번호 입력
            System.out.println("\n보너스 번호를 입력해 주세요.");
            int bonusNumber = Integer.parseInt(Console.readLine());
            validateBonusNumber(bonusNumber, winningNumbers);

            // 당첨 결과 출력
            printStatistics(tickets, winningLotto, bonusNumber, amount);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * 구입 금액 유효성 검사
     */
    private static void validatePurchaseAmount(int amount) {
        if (amount % LOTTO_PRICE != 0 || amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위로 입력해야 합니다.");
        }
    }

    /**
     * 랜덤 로또 번호 생성
     */
    private static List<Lotto> generateLottoTickets(int count) {
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            Collections.sort(numbers);
            tickets.add(new Lotto(numbers));
        }
        return tickets;
    }

    /**
     * 쉼표로 구분된 문자열을 List<Integer>로 변환
     */
    private static List<Integer> parseNumbers(String input) {
        try {
            String[] split = input.split(",");
            List<Integer> numbers = new ArrayList<>();
            for (String s : split) {
                int num = Integer.parseInt(s.trim());
                if (num < 1 || num > 45) {
                    throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이여야 합니다.");
                }
                numbers.add(num);
            }
            return numbers;
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 올바른 형식으로 입력해야 합니다. 예: 1,2,3,4,5,6");
        }
    }

    /**
     * 보너스 번호 유효성 검사
     */
    private static void validateBonusNumber(int bonus, List<Integer> winningNumbers) {
        if (bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");
        }
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    /**
     * 당첨 결과 계산 및 출력
     */
    private static void printStatistics(List<Lotto> tickets, Lotto winningLotto, int bonus, int amount) {
        Map<String, Integer> result = new LinkedHashMap<>();
        result.put("3", 0);
        result.put("4", 0);
        result.put("5", 0);
        result.put("5_bonus", 0);
        result.put("6", 0);

        for (Lotto ticket : tickets) {
            int matchCount = ticket.countMatches(winningLotto.getNumbers());
            boolean bonusMatch = ticket.getNumbers().contains(bonus);
            if (matchCount == 6) result.put("6", result.get("6") + 1);
            else if (matchCount == 5 && bonusMatch) result.put("5_bonus", result.get("5_bonus") + 1);
            else if (matchCount == 5) result.put("5", result.get("5") + 1);
            else if (matchCount == 4) result.put("4", result.get("4") + 1);
            else if (matchCount == 3) result.put("3", result.get("3") + 1);
        }

        System.out.println("\n당첨 통계");
        System.out.println("---");
        System.out.printf("3개 일치 (5,000원) - %d개%n", result.get("3"));
        System.out.printf("4개 일치 (50,000원) - %d개%n", result.get("4"));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", result.get("5"));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", result.get("5_bonus"));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", result.get("6"));

        // 수익률 계산
        double profit = (result.get("3") * 5000)
                + (result.get("4") * 50000)
                + (result.get("5") * 1500000)
                + (result.get("5_bonus") * 30000000)
                + (result.get("6") * 2000000000);

        double rate = (profit / amount) * 100;
        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }
}
