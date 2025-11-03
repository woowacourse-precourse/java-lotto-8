package lotto;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // 1. 로또 구매
        final LottoMachine machine = new LottoMachine();

        final int money = readMoney();
        final Person person = new Person(money);

        final int count = money / 1000;
        System.out.println(count + "개를 구매했습니다.");
        for (int i = 0; i < count; i++) {
            Lotto lotto = machine.createLotto();
            person.buy(lotto);
            System.out.println(lotto);
        }

        // 2. 당첨 번호 추첨
        final WinningLotto winning = readWinningLotto();

        // 3. 당첨 통계 출력
        final Statistics stats = new Statistics(person.getSpentMoney());
        for (Lotto lotto : person.getLottos()) {
            final Rank rank = winning.rankOf(lotto);
            stats.add(rank);
        }
        stats.print();
    }

    private static int readMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        final String s = Console.readLine();
        try {
            final int m = Integer.parseInt(s.trim());
            if (m <= 0 || m % 1000 != 0)
                throw new IllegalArgumentException();
            return m;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 올바른 금액을 입력해주세요.");
        }
    }

    private static WinningLotto readWinningLotto() {
        final List<Integer> winning = readWinningNumbers();
        final int bonus = readBonusNumber();
        return new WinningLotto(winning, bonus);
    }

    private static List<Integer> readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        final String line = Console.readLine();
        final String[] parts = line.split(",");
        if (parts.length != 6) throw new IllegalArgumentException("[ERROR] 당첨 번호는 쉼표로 구분된 6개여야 합니다.");

        final List<Integer> nums = new ArrayList<>(6);
        for (String p : parts) nums.add(parseBounded(p.trim()));

        final Set<Integer> set = new HashSet<>(nums);
        if (set.size() != 6) throw new IllegalArgumentException("[ERROR] 당첨 번호 중복 불가.");
        return nums;
    }

    private static int readBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        final String s = Console.readLine();
        return parseBounded(s.trim());
    }

    private static int parseBounded(String s) {
        try {
            final int n = Integer.parseInt(s);
            if (n < 1 || n > 45) throw new IllegalArgumentException();
            return n;
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 번호는 1~45 범위의 정수여야 합니다.");
        }
    }
}
