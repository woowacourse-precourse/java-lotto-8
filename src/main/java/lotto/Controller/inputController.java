package lotto.Controller;

import static camp.nextstep.edu.missionutils.Console.readLine;
import static lotto.Controller.printController.printLottoMoney;
import static lotto.Controller.printController.printMoney;
import static lotto.Lotto.setLottoNumber;
import static lotto.Service.totalvalidate.totalValidateMoney;

public class inputController {

    public static void inputMoney() {
        while (true) {
            System.out.println("구입금액을 입력해 주세요.");
            String lottoMoney = readLine();
            try {
                setLottoNumber(totalValidateMoney(lottoMoney));
                printMoney();
                printLottoMoney();
                break;
            } catch (Exception e) {
                System.err.println("[ERROR] " + e.getMessage());
            }
        }
    }
}
