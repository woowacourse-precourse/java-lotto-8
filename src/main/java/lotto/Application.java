package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

public class Application {
    static Map<Rank, Integer> rankMap = new HashMap<>();
    static List<Integer> winningNumberList;
    static int bonusNumber;
    static int inputMoney;

    public static void main(String[] args) {
        // 등수 맵 초기화
        rankMap.put(Rank.First, 0);
        rankMap.put(Rank.Second, 0);
        rankMap.put(Rank.Third, 0);
        rankMap.put(Rank.Fourth, 0);
        rankMap.put(Rank.Fifth, 0);

        // 로또 구입 금액 입력
        System.out.println("구입금액을 입력해 주세요.");
        inputMoney = parsePurchaseMoney(Console.readLine());

        // 금액에 맞게 로또 구매
        List<Lotto> lottoList = new ArrayList<>();

        int purchaseCount = inputMoney / 1000;

        // 구매한 로또 번호 출력
        StringBuilder sb = new StringBuilder();
        sb.append(purchaseCount).append("개를 구매했습니다.\n");

        for (int i = 0; i < purchaseCount; i++) {
            Lotto lotto = buyLotto();
            lottoList.add(lotto);
            sb.append(lotto.printNumbers()).append("\n");
        }
        System.out.println(sb.toString());

        // 당첨 번호 입력
        System.out.println("당첨 번호를 입력해 주세요.");
        String winningNumbersInput = Console.readLine();
        StringTokenizer tokenizer = new StringTokenizer(winningNumbersInput, ",");
        // 예외처리
        validateWinningNumberCount(tokenizer.countTokens());

        // 보너스 번호 입력
        System.out.println("보너스 번호를 입력해 주세요.");
        // 입력, 예외처리
        bonusNumber = parsePositiveNumber(Console.readLine(), "[ERROR] 보너스 번호는 숫자여야 합니다.");
        validatePositive(bonusNumber, "[ERROR] 보너스 번호는 0보다 커야 합니다.");

        winningNumberList = new ArrayList<>();
        // 당첨 번호 중복 겁사를 위한 임시 셋
        Set<Integer> winningNumberSet = new HashSet<>();
        
        while (tokenizer.hasMoreTokens()) {
            int number = parsePositiveNumber(tokenizer.nextToken().trim(), "[ERROR] 당첨 번호는 숫자여야 합니다.");
            validatePositive(number, "[ERROR] 당첨 번호는 0보다 커야 합니다.");
            validateNotDuplicate(winningNumberSet, number, "[ERROR] 당첨 번호는 중복될 수 없습니다.");
            winningNumberList.add(number);
        }
        validateBonusNotDuplicate(winningNumberSet, bonusNumber, "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");

        compareLotto(lottoList);
        aggregateLotto();
    }

    // 로또 발행 메서드
    public static Lotto buyLotto() {
        return new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6));
    }

    // 당첨 번호 대조 메서드
    public static void compareLotto(List<Lotto> lottoList) {
        for (Lotto lotto : lottoList) {
            Rank rank = lotto.compare(winningNumberList, bonusNumber);
            if (rank == null) {
                continue;
            }
            rankMap.put(rank, rankMap.get(rank) + 1);
        }
    }

    // 상금 수익률 계산 메서드
    public static double calculateRateOfReward() {
        double sum = 0;

        // Map의 Rank마다 상금 계산 후 합산
        for (Map.Entry<Rank, Integer> entry : rankMap.entrySet()) {
            sum += entry.getKey().calculateReward(entry.getValue());
        }

        double rate = sum / inputMoney * 100;

        return Math.round(rate * 10) / 10.0;
    }

    // 결과 출력 메서드
    public static void aggregateLotto() {
        StringBuilder sb = new StringBuilder();
        sb.append("당첨 통계\n---\n");
        sb.append("3개 일치 (5,000원) - " + rankMap.get(Rank.Fifth) + "개\n");
        sb.append("4개 일치 (50,000원) - " + rankMap.get(Rank.Fourth) + "개\n");
        sb.append("5개 일치 (1,500,000원) - " + rankMap.get(Rank.Third) + "개\n");
        sb.append("5개 일치, 보너스 볼 일치 (30,000,000원) - " + rankMap.get(Rank.Second) + "개\n");
        sb.append("6개 일치 (2,000,000,000원) - " + rankMap.get(Rank.First) + "개\n");

        sb.append("총 수익률은 " + calculateRateOfReward() + "%입니다.");
        System.out.println(sb.toString());
    }

    // 로또 구입 금액 예외처리
    private static int parsePurchaseMoney(String input) {
        int money = parsePositiveNumber(input, "[ERROR] 로또 구입 금액은 숫자여야 합니다.");
        validatePositive(money, "[ERROR] 로또 구입 금액은 0보다 커야 합니다.");
        return money;
    }

    // 숫자 검증
    private static int parsePositiveNumber(String input, String nonNumericMessage) {
        try {
            if (input == null) {
                throw new IllegalArgumentException(nonNumericMessage);
            }
            String trimmed = input.trim();
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException(nonNumericMessage);
            }
            return Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nonNumericMessage);
        }
    }

    // 0보다 큰지 검증
    private static void validatePositive(int number, String message) {
        if (number <= 0) {
            throw new IllegalArgumentException(message);
        }
    }

    // 당첨 번호 중복 검사
    private static void validateNotDuplicate(Set<Integer> numbers, int number, String message) {
        if (!numbers.add(number)) {
            throw new IllegalArgumentException(message);
        }
    }

    // 보너스 번호가 당첨 번호와 중복되는지 검사
    private static void validateBonusNotDuplicate(Set<Integer> numbers, int bonus, String message) {
        if (numbers.contains(bonus)) {
            throw new IllegalArgumentException(message);
        }
    }

    // 당첨 번호 개수 검증
    private static void validateWinningNumberCount(int count) {
        if (count != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }
}
