package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public static final String READ_BUY_AMOUNT_MESSAGE = "구입금액을 입력해 주세요.";
    public static final String READ_WINER_LOTTO_NUMBER_MESSAGE = "당첨 번호를 입력해 주세요.";
    public static final String READ_BONUS_LOTTO_NUMBER_MESSAGE = "\n보너스 번호를 입력해 주세요.";

    public String read(String message) {
        System.out.println(message);
        return Console.readLine();
    }
}
