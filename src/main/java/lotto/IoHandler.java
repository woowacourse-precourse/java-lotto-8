package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class IoHandler {
    public static int getMoney(){
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        try {
            int money = Integer.parseInt(input);
            if (money % 1000 != 0) {
                throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다. 다시 시도해주세요.");
            }
            return money;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력 가능합니다. 다시 시도해주세요.");
        }
    }

    public static void printLotto(int lottoCounts, List<Lotto> publishedLottos){
        System.out.println(lottoCounts + "개를 구매했습니다.");
        for (Lotto lotto : publishedLottos) {
            System.out.println(lotto.printNumbers());
        }
    }

    public static String readWinningNumbers(){
        System.out.println("당첨 번호를 입력해 주세요.");
        return Console.readLine();
    }

    public static int readBonusWinningNumber(){
        System.out.println("보너스 번호를 입력해 주세요.");
        String input = Console.readLine();
        try {
            int number = Integer.parseInt(input);
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다. 다시 시도해주세요.");
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력 가능합니다. 다시 시도해주세요.");
        }
    }
}
