package lotto.Controller;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class inputLottoMoney {

    public static void inputMoney() {
        while (true) {
            System.out.println("구입금액을 입력해 주세요.");
            String LottoMoney = readLine();
            try {

            } catch (Exception e) {
                throw new RuntimeException(e);
            }


        }

    }

}
