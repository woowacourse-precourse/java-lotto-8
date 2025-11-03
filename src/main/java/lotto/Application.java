package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        int amount = getAmount();
        int lottoCount = getLottoCount(amount);

        List<Lotto> lottoList = issueLotto(lottoCount);
        printLottoInfo(lottoList);

        List<Integer> winningNumbers = getWinningNumbers();
        int bonusNumber = getBonusNumber(winningNumbers);

        int[] rankCount = checkRank(lottoList, winningNumbers, bonusNumber);
        print(rankCount);
        calculate(amount, rankCount);
    }

    static int getAmount() {
        while (true) {
            System.out.println("구입금액을 입력해 주세요.");
            try {
                int amount = Parser.parseAmount(Console.readLine());
                LottoValidator.validateAmount(amount);
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int getLottoCount(int amount) {
        return amount/LottoConfig.DEFAULT.getPrice();
    }

    static List<Integer> getWinningNumbers() {
        while (true) {
            System.out.println("당첨 번호를 입력해 주세요.");
            try {
                List<Integer> numbers = Parser.parseNumbers(Console.readLine());
                LottoValidator.validateNumbers(numbers);
                return numbers;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static int getBonusNumber(List<Integer> numbers) {
        while (true) {
            System.out.println("보너스 번호를 입력해 주세요.");
            try {
                int bonusNumber = Parser.parseNumber(Console.readLine());
                LottoValidator.validateBonusNumber(numbers, bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static List<Lotto> issueLotto(int count) {
        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Lotto lotto = new Lotto(getNumbers());
            lottoList.add(lotto);
        }
        return lottoList;
    }

    private static List<Integer> getNumbers() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }

    static int[] checkRank(List<Lotto> lottoList, List<Integer> winningNumbers, int bonusNumber) {
        int[] rankCount = new int[6];
        for (Lotto lotto : lottoList) {
            int matchCount = lotto.compare(winningNumbers);
            boolean bonus = lotto.containBonusNumber(bonusNumber);
            rankCount[LottoConfig.DEFAULT.rank(matchCount, bonus)]++;
        }
        return rankCount;
    }

    static void printLottoInfo(List<Lotto> lottoList) {
        StringBuilder sb = new StringBuilder();
        sb.append(lottoList.size()).append("개를 구매했습니다.\n");
        for (Lotto lotto : lottoList) {
            sb.append("[");
            sb.append(lotto.getNumbers().stream()
                                        .map(String::valueOf)
                                        .collect(Collectors.joining(", ")));
            sb.append("]\n");
        }
        System.out.println(sb);
    }

    static void print(int[] rankCount) {
        StringBuilder sb = new StringBuilder();
        sb.append("당첨 통계\n---\n");

        sb.append("3개 일치 (5,000원) - ").append(rankCount[5]).append("개\n");
        sb.append("4개 일치 (50,000원) - ").append(rankCount[4]).append("개\n");
        sb.append("5개 일치 (1,500,000원) - ").append(rankCount[3]).append("개\n");
        sb.append("5개 일치, 보너스 볼 일치 (30,000,000원) - ").append(rankCount[2]).append("개\n");
        sb.append("6개 일치 (2,000,000,000원) - ").append(rankCount[1]).append("개\n");
        System.out.println(sb);
    }

    static void calculate(int amount, int[] rankCount) {
        double total = 0;
        for (int i = 0; i < rankCount.length; i++) {
            total += rankCount[i] * LottoConfig.DEFAULT.getWinnings()[i];
        }
        double rate = total / amount * 100;
        System.out.println("총 수익률은 " + (Math.round(rate * 10) / 10.0) + "%입니다.");
    }
}
