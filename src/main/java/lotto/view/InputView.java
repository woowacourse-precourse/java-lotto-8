package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import java.util.Scanner;
import lotto.domain.WinningLotto;
import lotto.util.StringUtils;
import lotto.util.ValidationUtils;

public class InputView {

    private static final String INPUT_MONEY_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String INPUT_WINNING_MESSAGE = "당첨 번호를 입력해 주세요.";
    private static final String INPUT_BONUS_MESSAGE = "보너스 번호를 입력해 주세요.";

    public int inputMoney(){
        System.out.println(INPUT_MONEY_MESSAGE);
        String input = Console.readLine();
        int money = StringUtils.toInt(input);
        ValidationUtils.validateMoney(money);
        return money;
    }

    public WinningLotto inputWinningLotto(){
        System.out.println();
        System.out.println(INPUT_WINNING_MESSAGE);
        String input = Console.readLine();
        List<Integer> numbers = StringUtils.toIntList(input);

        System.out.println();
        System.out.println(INPUT_BONUS_MESSAGE);
        String bonusInput = Console.readLine();
        int bonus = StringUtils.toInt(bonusInput);
        return new WinningLotto(numbers, bonus);
    }
}
