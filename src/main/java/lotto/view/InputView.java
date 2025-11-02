package lotto.view;

import camp.nextstep.edu.missionutils.Console;

/**
 * 콘솔을 통해 사용자의 입력을 받는 기능을 제공하는 클래스입니다.
 */
public class InputView {
    private final String INPUT_PROMPT_FOR_AMOUNT = "구입금액을 입력해 주세요.";
    private final String INPUT_PROMPT_FOR_LOTTO = "당첨 번호를 입력해 주세요.";
    private final String INPUT_PROMPT_FOR_BONUS = "보너스 번호를 입력해 주세요.";

    public String readAmount() {
        System.out.println(INPUT_PROMPT_FOR_AMOUNT);
        return Console.readLine();
    }

    public String readLotto() {
        System.out.println();
        System.out.println(INPUT_PROMPT_FOR_LOTTO);
        return Console.readLine();
    }

    public String readBonus() {
        System.out.println();
        System.out.println(INPUT_PROMPT_FOR_BONUS);
        return Console.readLine();
    }
}
