package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class IoHandler {
    public static int getMoney(){
        System.out.println("구입금액을 입력해 주세요.");
        return LottoValidator.validateMoney(Console.readLine());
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
        return LottoValidator.validateBonusNumber(Console.readLine());
    }
}
