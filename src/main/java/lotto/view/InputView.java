package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.Lotto;

import java.util.ArrayList;
import java.util.List;

public class InputView {

    public static int purchasePrice() {
        System.out.println("구입금액을 입력해 주세요.");
        int input = Integer.parseInt(Console.readLine());
        System.out.println();
        return input;
    }

    public static Lotto winningNumbers() {
        List<Integer> numbers = new ArrayList<>();

        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        String[] inputNumbers = input.split(",");

        for(String inputNumber : inputNumbers) {
            numbers.add(Integer.parseInt(inputNumber));
        }

        return new Lotto(numbers);
    }

    public static int bonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        int bonusNumber = Integer.parseInt(Console.readLine());
        System.out.println();

        return bonusNumber;
    }
}
