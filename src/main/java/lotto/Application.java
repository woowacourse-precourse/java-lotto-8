package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class Application {
    public static final String ERROR_INVALID_NUMBER = "[ERROR] 올바른 숫자를 입력해 주세요.";
    public static void main(String[] args) {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 입력값이 없습니다.");
        }
        List<Lotto> lottoList = new ArrayList<>();
        int amount;
        int LottoCount;

        try {
            amount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println(ERROR_INVALID_NUMBER);
            return;
        }
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 1000원 단위로 입력해 주세요.");
        } else if (amount > 100000000) { // 1억원
            throw new IllegalArgumentException("[ERROR] 구입금액은 1억 원을 초과할 수 없습니다.");

        } else {
            LottoCount = amount / 1000;
            System.out.println(LottoCount + "개를 구매했습니다.");
        }

        for(int i = 0; i < LottoCount; i++) {
            List<Integer> numbers = new ArrayList<> (Randoms.pickUniqueNumbersInRange(1, 45, 6));
            Collections.sort(numbers);
            lottoList.add(new Lotto(numbers));
            System.out.println(numbers);
        }

        System.out.println("당첨 번호를 입력해 주세요.");
        String inputWinningNumbers = Console.readLine();
        if (inputWinningNumbers == null || inputWinningNumbers.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 입력값이 없습니다.");
        }
        List<Integer> winningNumbers = new ArrayList<>();
        try {
            for(String winningNumber : inputWinningNumbers.split(",")) {
                winningNumbers.add(Integer.parseInt(winningNumber));
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 올바른 숫자를 입력해 주세요.");
        }
        if(winningNumbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 정확히 6개여야 합니다.");
        }
        if (new HashSet<>(winningNumbers).size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }
        System.out.println("보너스 번호를 입력해 주세요.");
        String inputBonusNumber = Console.readLine();
        int bonusNumber;
        try {
            bonusNumber = Integer.parseInt(inputBonusNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 올바른 숫자를 입력해 주세요.");
        }
        if(bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 올바른 숫자 (1~45)를 입력해 주세요.");
        }
        for(int number : winningNumbers) {
            if(number == bonusNumber) {
                throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
            }
        }
        HashMap<Integer, Integer> map = new HashMap<>();
        for(Lotto lotto : lottoList) {
            int matchCount = 0;
            for (int number : lotto.getNumbers()) {
                if (winningNumbers.contains(number)) {
                    matchCount++;
                }
            }
            boolean hasBonus = lotto.getNumbers().contains(bonusNumber);

            int rank = 0;
            if (matchCount == 6)
                rank = 1;
            else if (matchCount == 5 && hasBonus)
                rank = 2;
            else if (matchCount == 5)
                rank = 3;
            else if (matchCount == 4)
                rank = 4;
            else if (matchCount == 3)
                rank = 5;

            if (rank > 0) {
                map.put(rank, map.getOrDefault(rank, 0) + 1);
            }
        }

        System.out.println("당첨 통계");
        System.out.println("---------");
        System.out.println("3개 일치 (5,000원) - " + map.getOrDefault(5, 0) + "개");
        System.out.println("4개 일치 (50,000원) - " + map.getOrDefault(4, 0) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + map.getOrDefault(3, 0) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + map.getOrDefault(2, 0) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + map.getOrDefault(1, 0) + "개");

        long totalPrize = 0;
        totalPrize = map.getOrDefault(5, 0) * 5000 +
                map.getOrDefault(4, 0) * 50000 +
                map.getOrDefault(3, 0) * 1500000 +
                map.getOrDefault(2, 0) * 30000000 +
                map.getOrDefault(1, 0) * 2000000000;
        double yield = (double) totalPrize / amount * 100;
        System.out.printf("총 수익률은 %.1f%%입니다.%n", yield);

    }
}
