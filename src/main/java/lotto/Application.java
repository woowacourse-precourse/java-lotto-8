package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Application {
    public static void main(String[] args) {
        Money money = readMoney();
        int count = money.getLottoCount();

        System.out.println("\n" + count + "개를 구매했습니다.");
        LottoGenerator generator = new LottoGenerator();
        List<Lotto> tickets = new ArrayList<>();

        // 1. 로또 발행 및 출력
        for (int i = 0; i < count; i++) {
            Lotto lotto = generator.generate();
            tickets.add(lotto);
            // Lotto 클래스에서 numbers를 정렬하고 복사본을 반환하므로 안전
            System.out.println(lotto.getNumbers());
        }

        // 2. 당첨 번호 및 보너스 번호 입력
        WinningNumbers winningNumbers = readWinningNumbers();

        // 3. 결과 계산 및 통계 출력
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
                return new Money(amount);
            } catch (NumberFormatException e) {
                // 숫자가 아닌 문자열 입력 (예: "1000j") 처리
                System.out.println("[ERROR]");
            } catch (IllegalArgumentException e) {
                // Money 생성자에서 던지는 1000원 단위/양수 여부 예외 처리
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

                // WinningNumbers 생성자 내부에서 파싱, 유효성 검사, 중복 검사 모두 수행
                return new WinningNumbers(numbers, bonus);
            } catch (IllegalArgumentException e) {
                // WinningNumbers가 던지는 모든 유효성 예외 처리
                System.out.println("[ERROR]");
            }
        }
    }

    private static void printStatistics(LottoResult result, int spentMoney) {
        System.out.println("\n당첨 통계\n---");

        // EnumMap에서 결과를 가져와 출력 (Rank의 선언 순서대로 출력되어야 함)
        Map<Rank, Integer> results = result.getResults();

        System.out.printf("3개 일치 (5,000원) - %d개%n", results.get(Rank.FIFTH));
        System.out.printf("4개 일치 (50,000원) - %d개%n", results.get(Rank.FOURTH));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", results.get(Rank.THIRD));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", results.get(Rank.SECOND));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", results.get(Rank.FIRST));

        System.out.printf("총 수익률은 %.1f%%입니다.%n", result.getProfitRate(spentMoney));
    }
}