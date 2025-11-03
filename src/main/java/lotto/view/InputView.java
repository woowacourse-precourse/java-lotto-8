package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private static final String INPUT_LOTTO_AMOUNT = "구입금액을 입력해 주세요.";
    private static final String INPUT_WINNING_LOTTO_NUMBERS = "당첨 번호를 입력해 주세요.";
    private static final String INPUT_WINNING_BONUS_LOTTO_NUMBER = "보너스 번호를 입력해 주세요.";

    public String inputAmount() {
        System.out.println(INPUT_LOTTO_AMOUNT);
        return Console.readLine();
    }

    public String inputWiningLottoNumbers() {
        System.out.println(INPUT_WINNING_LOTTO_NUMBERS);
        return Console.readLine();
    }

    public String inputWiningBonusLottoNumber() {
        System.out.println();
        System.out.println(INPUT_WINNING_BONUS_LOTTO_NUMBER);
        return Console.readLine();
    }
}
