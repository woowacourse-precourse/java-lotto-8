package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Input {
    private static final String INPUT_MONEY_PROMPT = "구입금액을 입력해 주세요.";
    private static final String LOTTO_NUMBER_PROMPT = "\n당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_PROMPT = "\n보너스 번호를 입력해 주세요.";

    public static String readInputMoney() {
        System.out.println(INPUT_MONEY_PROMPT);
        return Console.readLine();
    }

    public static String readLottoNumbers() {
        System.out.println(LOTTO_NUMBER_PROMPT);
        return Console.readLine();
    }

    public static String readBonusNumber() {
        System.out.println(BONUS_NUMBER_PROMPT);
        return Console.readLine();
    }
}
