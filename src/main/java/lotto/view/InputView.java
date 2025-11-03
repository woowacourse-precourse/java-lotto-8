package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.model.Lotto;

import java.util.ArrayList;
import java.util.List;

import static java.lang.Integer.parseInt;

public class InputView {

    public static int readPurchaseAmount() {
        System.out.println("구입 금액을 입력해주세요.");
        String input = Console.readLine();
        //null 또는 공백 입력
        if(input==null||input.trim().equals("")) {
            throw new IllegalArgumentException("[ERROR] 금액을 입력해주세요.");
        }
        //숫자가 아닐 때
        try{
            Integer.parseInt(input);

        }catch (NumberFormatException e){
            throw new IllegalArgumentException("[ERROR] 숫자가 아닙니다.");
        }

        return Integer.parseInt(input);
    }

    public static Lotto readWinNumbers() {
        System.out.println("당첨 번호를 입력해주세요.");

        String input = Console.readLine();
        String[] tokens = input.split(",");
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            numbers.add(parseInt(token.trim()));
        }
        return new Lotto(numbers);
    }

    public static int readBonusNumber() {
        System.out.println("보너스 번호를 입력해주세요.");
        return Integer.parseInt(Console.readLine().trim());
    }
}
