package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Scanner;

public class InputView {

    private static final String INPUT_COST_MESSAGE = "구입금액을 입력해 주세요.";
    public int inputCost(){
        System.out.println(INPUT_COST_MESSAGE);
        String input = Console.readLine();
        //검증
        return Integer.parseInt(input);
    }
}
