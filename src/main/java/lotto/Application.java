package lotto;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        Application app = new Application();
        app.run();
    }

    public void run() {
        int money = inputMoney();
        List<Lotto> lottos = makeLottos(money);

        Lotto winNumber = inputWinNumber();
        int bonusNumber = inputBonusNumber(winNumber);

        checkWin(lottos, winNumber, bonusNumber);

    }

    private int inputMoney() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String input = camp.nextstep.edu.missionutils.Console.readLine();
                int money = Integer.parseInt(input);

                validateMoney(money);

                return money;
            } catch (NumberFormatException e) { // <-- 이 부분을 추가
                System.out.println("[ERROR] 숫자만 입력해주세요.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void validateMoney(int money) {
        if (money % 1000 != 0 || money < 1000) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위이어야 합니다.");
        }
    }

    private List<Lotto> makeLottos(int money) {
        int count = money / 1000;
        LottoGenerator lottogenerator = new LottoGenerator();
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            lottos.add(lottogenerator.generate());
        }

        System.out.println(count + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }

        return lottos;
    }

    private Lotto inputWinNumber() {
        while (true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요.");
                String input = camp.nextstep.edu.missionutils.Console.readLine();

                String[] winNumber = input.split(",");
                List<Integer> numbers = new ArrayList<>();
                for (String num : winNumber) {
                    int number = Integer.parseInt(num.trim());
                    numbers.add(number);
                }

                return new Lotto(numbers);
            } catch(NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력해주세요.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int inputBonusNumber(Lotto winNumber) {
        while (true) {
            try {
                System.out.println("보너스 번호를 입력해 주세요.");
                String input = camp.nextstep.edu.missionutils.Console.readLine();
                int bonusNumber = Integer.parseInt(input.trim());

                validateBonusNumber(bonusNumber, winNumber);

                return bonusNumber;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력해주세요.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void validateBonusNumber(int bonusNumber, Lotto winNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (winNumber.getNumbers().contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private LottoRank getRank(Lotto lotto, Lotto winNumber, int bonusNumber) {
        long matchCount = lotto.getNumbers().stream()
                .filter(winNumber.getNumbers()::contains)
                .count();

        if (matchCount == 6) return LottoRank.FIRST;
        if (matchCount == 5 && lotto.getNumbers().contains(bonusNumber)) return LottoRank.SECOND;
        if (matchCount == 5) return LottoRank.THIRD;
        if (matchCount == 4) return LottoRank.FOURTH;
        if (matchCount == 3) return LottoRank.FIFTH;

        return LottoRank.NONE;
    }

    private int[] checkLottosRank(List<Lotto> lottos, Lotto winNumber, int bonusNumber){
        int[] rankCount = new int[5];

        for(Lotto lotto : lottos) {
            LottoRank rank = getRank(lotto, winNumber, bonusNumber);

            if (rank == LottoRank.FIFTH) rankCount[0]++;
            if (rank == LottoRank.FOURTH) rankCount[1]++;
            if (rank == LottoRank.THIRD) rankCount[2]++;
            if (rank == LottoRank.SECOND) rankCount[3]++;
            if (rank == LottoRank.FIRST) rankCount[4]++;
        }
        return rankCount;
    }

    private void printResults(int[] rankCount, int ticketCount) {
        long[] prizes = {5_000, 50_000, 1_500_000, 30_000_000, 2_000_000_000};

        System.out.println("3개 일치 (5,000원) - " + rankCount[0] + "개");
        System.out.println("4개 일치 (50,000원) - " + rankCount[1] + "개");
        System.out.println("5개 일치 (1,500,000원) - " + rankCount[2] + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + rankCount[3] + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + rankCount[4] + "개");

        long totalWin = 0;
        for(int i=0; i<5; i++) totalWin += rankCount[i] * prizes[i];

        double rate = (double) totalWin / (ticketCount * 1000) * 100;
        System.out.printf("총 수익률은 %.1f%%입니다.%n", Math.round(rate * 10)/10.0);
    }

    private void checkWin( List<Lotto> lottos, Lotto winNumber, int bonusNumber) {
        int[] rankCount = checkLottosRank(lottos, winNumber, bonusNumber);
        printResults(rankCount, lottos.size());
    }
}