package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.validator.Validator;

public class InputView {

    public static int readPurchaseBill() {
        System.out.println("구입 금액을 입력해 주세요.");

        // 입력 + validate -> validate문에서 발생시킨 Exception 그대로 전달
        return Validator.validatePurchaseBill(Console.readLine());
    }
}
