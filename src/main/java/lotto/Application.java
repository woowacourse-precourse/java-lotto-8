package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Application {
    Lotto lotto;
    int lottoCount;
    int bonusNum;
    int money;
    List<List<Integer>> lottoList = new ArrayList<>();

    public static void main(String[] args) {
        Application run = new Application();

        run.inputMoney();
        run.randomLotto();
        run.answerNumbers();
        run.bonusNumber();
        run.correctCount();
        run.calculateMoney();
    }

    public int inputMoney() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String moneyinput = Console.readLine();
                this.money = Integer.parseInt(moneyinput);
                validateMoney();

                this.lottoCount = money/1000;
                return lottoCount;
            }
            catch (NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력해야 합니다.");
            }catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void validateMoney() {
        if (money % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
        }
    }


    public void randomLotto() {
        System.out.println();
        System.out.println(lottoCount + "개를 구매했습니다.");

        for(int i = 0; i < lottoCount; i++) {
            List<Integer> oneLotto = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            lottoList.add(oneLotto);
        }

        for (int i = 0; i < lottoCount; i++) {
            System.out.println(lottoList.get(i));
        }
    }

    public void answerNumbers() {
        while (true) {
            try {
                System.out.println();
                System.out.println("당첨 번호를 입력해주세요.");
                String correctNums = Console.readLine();
                List<Integer> numbers = parseNumbers(correctNums);
                validateNumbers(numbers);
                this.lotto = new Lotto(numbers);
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력해야 합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Integer> parseNumbers(String input) {
        String[] tokens = input.split(",");
        List<Integer> result = new ArrayList<>();
        for (String token : tokens) {
            result.add(Integer.parseInt(token));
        }
        return result;
    }

    private void validateNumbers(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
        for (int num : numbers) {
            if (num < 1 || num > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이여야 합니다.");
            }
        }
        if (numbers.size() != numbers.stream().distinct().count()) {
            throw new IllegalArgumentException("[ERROR] 중복된 숫자가 존재합니다.");
        }
    }


    public void bonusNumber() {
        while (true) {
            try {
                System.out.println();
                System.out.println("보너스 번호를 입력해 주세요.");
                String bonus = Console.readLine();
                int num = Integer.parseInt(bonus);
                validateBonus(num);
                this.bonusNum = num;
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력해야 합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
}
        }
    }

    void validateBonus(int num) {
        if (num < 1 || num > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");
        }
        if (lotto.getNumbers().contains(num)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }


    public void correctCount() {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        List<Integer> correctNums = lotto.getNumbers();

        int[] result = countResults(correctNums, bonusNum);

        System.out.println("3개 일치 (5,000원) - " + result[0] + "개");
        System.out.println("4개 일치 (50,000원) - " + result[1] + "개");
        System.out.println("5개 일치 (1,500,000원) - " + result[2] + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + result[3] + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + result[4] + "개");
    }

    public int[] countResults(List<Integer> correctNums, int bonusNum) {
        int three = 0, four = 0, five = 0, fiveBonus = 0, six = 0;

        for (List<Integer> lotto : lottoList) {
            int matchCount = countMatches(lotto, correctNums);
            boolean bonusMatch = lotto.contains(bonusNum);

            if (matchCount == 3) three++;
            if (matchCount == 4) four++;
            if (matchCount == 5 && bonusMatch) fiveBonus++;
            if (matchCount == 5 && !bonusMatch) five++;
            if (matchCount == 6) six++;
        }
        return new int[]{three, four, five, fiveBonus, six};
    }

    public int countMatches(List<Integer> lotto, List<Integer> correctNums) {
        int count = 0;
        for (int num : lotto) {
            if (correctNums.contains(num)) count++;
        }
        return count;
    }

    public void calculateMoney() {
        int[] matchCount = countResults(lotto.getNumbers(), bonusNum);

        int totalPrize = matchCount[0] * 5000
                        + matchCount[1] * 50000
                        + matchCount[2] * 1500000
                        + matchCount[3] * 30000000
                        + matchCount[4] * 2000000000;

        int usedMoney = lottoCount * 1000;
        double rate = (double) totalPrize / usedMoney * 100;

        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }
}
