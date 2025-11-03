package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        System.out.println("구입금액을 입력해 주세요.");
        Integer money;
        while (true) {
            try {
                money = Integer.valueOf(Console.readLine());
                if (money % 1000 != 0) {
                    throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위로 입력해야 합니다.");
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 유효하지 않은 숫자 형식입니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        Integer counts = money/1000;

        System.out.printf("%d개를 구매했습니다.%n", counts);

        List<List<Integer>> lottoNumsAsLists = Lotto.getLottoNums(counts);
        List<Lotto> purchasedLottos = new java.util.ArrayList<>();
        for(List<Integer> lottoNumList : lottoNumsAsLists){
            System.out.println(lottoNumList);
            purchasedLottos.add(new Lotto(lottoNumList));
        }

        Lotto winningLotto;
        while (true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요.");
                List<String> winningNumString = List.of(Console.readLine().split(","));
                List<Integer> winningNums = new  java.util.ArrayList<>();
                for (String num : winningNumString) {
                    winningNums.add(Integer.valueOf(num.trim()));
                }
                winningLotto = new Lotto(winningNums);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("보너스 번호를 입력해 주세요.");
        Integer bonus=Integer.valueOf(Console.readLine());

        System.out.println("\n당첨 통계");
        System.out.println("---");

        int[] rankCounts = new int[6]; // 0: miss, 1: 5th, 2: 4th, 3: 2nd, 4: 1st, 5: bonus

        for (Lotto lotto : purchasedLottos) {
            int matchCount = lotto.countMatches(winningLotto);
            boolean hasBonus = lotto.contains(bonus);

            if (matchCount == 6) {
                rankCounts[5]++;
            } else if (matchCount == 5 && hasBonus) {
                rankCounts[4]++;
            } else if (matchCount == 5) {
                rankCounts[3]++;
            } else if (matchCount == 4) {
                rankCounts[2]++;
            } else if (matchCount == 3) {
                rankCounts[1]++;
            }
        }

        long totalPrize = (long) rankCounts[1] * 5_000 +
                          (long) rankCounts[2] * 50_000 +
                          (long) rankCounts[3] * 1_500_000 +
                          (long) rankCounts[4] * 30_000_000 +
                          (long) rankCounts[5] * 2_000_000_000;

        double roi = ((double) totalPrize / money) * 100;

        System.out.printf("3개 일치 (5,000원) - %d개%n", rankCounts[1]);
        System.out.printf("4개 일치 (50,000원) - %d개%n", rankCounts[2]);
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", rankCounts[3]);
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", rankCounts[4]);
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", rankCounts[5]);
        System.out.printf("총 수익률은 %.1f%%입니다.%n", roi);
    }
}
