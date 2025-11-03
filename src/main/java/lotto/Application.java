package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        Money money = readMoney();
        int count = money.getLottoCount();

        System.out.println("\n" + count + "개를 구매했습니다.");
        LottoGenerator generator = new LottoGenerator();
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Lotto lotto = generator.generate();
            tickets.add(lotto);
            System.out.println(lotto.getNumbers()); // 안전하게 복사된 리스트 반환
        }

        WinningNumbers winningNumbers = readWinningNumbers();
        LottoResult result = new LottoResult();

        for (Lotto lotto : tickets) {
            result.addResult(lotto, winningNumbers);
        }

        printStatistics(result, money.getAmount());
    }

    private static Money readMoney() {
        while (true) {
            System.out.println("구입금액을 입력해 주세요.");
            String input = Console.readLine();
            try {
                int amount = Integer.parseInt(input);
                return new Money(amount); // Money 생성자에서 1000 단위 체크
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR]");
            }
        }
    }

    private static WinningNumbers readWinningNumbers() {
        while (true) {
            try {
                System.out.println("\n당첨 번호를 입력해 주세요.");
                String numbers = Console.readLine();
                System.out.println("\n보너스 번호를 입력해 주세요.");
                String bonus = Console.readLine();
                return new WinningNumbers(numbers, bonus); // 내부에서 검증, 예외 발생 시 재입력
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR]");
            }
        }
    }

    private static void printStatistics(LottoResult result, int spentMoney) {
        System.out.println("\n당첨 통계\n---");
        System.out.printf("3개 일치 (5,000원) - %d개%n", result.getResults().get(Rank.FIFTH));
        System.out.printf("4개 일치 (50,000원) - %d개%n", result.getResults().get(Rank.FOURTH));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", result.getResults().get(Rank.THIRD));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", result.getResults().get(Rank.SECOND));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", result.getResults().get(Rank.FIRST));
        System.out.printf("총 수익률은 %.1f%%입니다.%n", result.getProfitRate(spentMoney));
    }
}
