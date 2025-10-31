package lotto.View;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

import static lotto.Service.LottoValidator.*;

public class InputView {

    public int inputPurchaseAmount(){
        System.out.println("구입 금액을 입력해주세요");

        try {
            int amount = Integer.parseInt(Console.readLine());
            validatePurchaseAmount(amount);
            return amount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

    public List<Integer> inputWinningNumber() {
        System.out.println("당첨 번호를 입력해주세요");
        String input = Console.readLine();
        List<Integer> numbers = Arrays.stream(input.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();

        validateLottoNumber(numbers);
        return numbers;
    }

    public int inputBonusNumber(List<Integer> numbers) {
        System.out.println("보너스 번호를 입력해주세요");
        int input = Integer.parseInt(Console.readLine());
        validateBonusNumber(numbers, input);

        return input;
    }
}
