package lotto.Controller;

import static camp.nextstep.edu.missionutils.Console.readLine;
import static lotto.Controller.PrintController.printMoney;
import static lotto.Lotto.setLottoNumber;
import static lotto.Service.Totalvalidate.totalValidateMoney;

public class InputController {
    public static void inputMoney() {
        while (true) {
            System.out.println("구입금액을 입력해 주세요.");
            String lottoMoney = readLine();
            try {
                setLottoNumber(totalValidateMoney(lottoMoney));
                printMoney();
                break;
            } catch (Exception e) {
                System.err.println("[ERROR] " + e.getMessage());
            }
        }
    }

    public static void inputNumber() {
        while (true) {
            System.out.println("당첨 번호를 입력해 주세요.");
            String lottoNumber = readLine();
            try {

            } catch (Exception e) {
                System.err.println("[ERROR] " + e.getMessage());
            }

        }
    }
}
