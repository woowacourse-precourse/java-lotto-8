package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;

public class Application {
    private static int purchasePrice;
    private static int ticket;
    private static List<Lotto> lottos = new ArrayList<>();
    private static List<Integer> winnings = new ArrayList<>();
    private static int bonus = 0;
    private static int total = 0;
    private static Map<Rank, Integer> ranks = new EnumMap<>(Rank.class);

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        userInput();
        purchaseLotto(purchasePrice);
        lottoTicket();
        printLotto();
        winningNumberInput();
        bonusNumberInput();
        winningPrint();
    }

    private static void userInputValidation(String inputPrice) {
        if (inputPrice.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 구입금액이 비어있습니다.");
        }

        purchasePrice = Integer.parseInt(inputPrice);
        if (purchasePrice < 1000) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 최소 1000원 이상이여야 합니다.");
        }
    }

    private static void userInput() {
        while (true) {
            System.out.println("구입금액을 입력해 주세요.");
            String price = Console.readLine();
            try {
                userInputValidation(price);
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 구입금액은 숫자여야 합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void purchaseLotto(int purchasePrice) {
        ticket = purchasePrice / 1000;
        System.out.println(ticket + "개를 구매했습니다.");
    }

    private static void lottoTicket() {
        for (int i = 0; i < ticket; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            lottos.add(new Lotto(numbers));
        }
    }

    private static void printLotto() {
        for (Lotto lotto : lottos) {
            lotto.print();
        }
    }

    private static void numberValidation(List<Integer> winningNumbers) {
        if (winningNumbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }

        long count = winningNumbers.stream().distinct().count();
        if (count != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 유일한 숫자여야 합니다.");
        }

        for (Integer winningNumber : winningNumbers) {
            if (winningNumber < 1 || winningNumber > 45) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1 ~ 45 사이의 숫자여야 합니다.");
            }
        }
    }

    private static List<Integer> parsingWinningNumber(String inputWinningNumbers) {
        String[] splitWinningNumbers = inputWinningNumbers.split(",");
        List<Integer> winningNumbers = Arrays.stream(splitWinningNumbers)
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
        numberValidation(winningNumbers);

        return winningNumbers;
    }

    private static void winningNumberInput() {
        while (true) {
            System.out.println("당첨 번호를 입력해 주세요.");
            String inputWinningNumbers = Console.readLine();
            try {
                winnings = parsingWinningNumber(inputWinningNumbers);
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 당첨 번호는 숫자여야 합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void bonusNumberValidation(int bonusNumber, List<Integer> winningsNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1 ~ 45 사이의 숫자여야 합니다.");
        }

        if (winningsNumber.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복 될 수 없습니다");
        }
    }

    private static void bonusNumberInput() {
        while (true) {
            System.out.println("보너스 번호를 입력해 주세요.");
            String bonusNumberInput = Console.readLine();
            try {
                int bonusNumber = Integer.parseInt(bonusNumberInput);
                bonusNumberValidation(bonusNumber, winnings);
                bonus = bonusNumber;
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 보너스 번호는 숫자여야 합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static Rank getRank(int match, boolean isBonus) {
        if (match == 5 && isBonus) {
            return Rank.SECOND;
        }

        return Arrays.stream(Rank.values())
                .filter(rank -> (rank.getMatch() == match) && !rank.hasBonus())
                .findAny()
                .orElse(Rank.FAIL);
    }

    private static void initializationRank() {
        for (Rank rank : Rank.values()) {
            ranks.put(rank, 0);
        }
    }

    private static void winning() {
        initializationRank();

        for (Lotto lotto : lottos) {
            int match = lotto.getMatch(winnings);
            boolean isBonus = lotto.hasNumber(bonus);

            Rank rank = getRank(match, isBonus);

            ranks.put(rank, (ranks.get(rank) + 1));
            total += rank.getMoney();
        }
    }

    private static void winningPrint() {
        System.out.println("당첨 통계");
        System.out.println("---");

        winning();

        System.out.println("3개 일치 (5,000원) - " + ranks.get(Rank.FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + ranks.get(Rank.FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + ranks.get(Rank.THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + ranks.get(Rank.SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + ranks.get(Rank.FIRST) + "개");

        double profit = ((double) total / purchasePrice) * 100;
        System.out.printf("총 수익률은 %.1f%% 입니다.", profit);
    }

}
