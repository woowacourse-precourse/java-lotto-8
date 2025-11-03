package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.Validator;

import java.util.Arrays;
import java.util.list;
import java.util.stream.Collectors;

public class InputView {
    public int readPurchaseAmount() {
        System.out.println("구임금액을 입력해 주세요.");
        String input = Console.readLine();
        int amount = Validator.parseInt(input);
        Validator.validatePurchaseAmount(amount);

        return amount;
    }

    public List<Integer> readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        List<Integer> num = Arrays.stream(input.split(","))
                .map(Validator::parseInt)
                .collect(Collector.toList());
        Validator.validateWinNum(num);
        return num;
    }

    public int readBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        String input = Console.readLine();
        int num = Validator.parseInt(input);
        Validator.validateBonusNum(num);

        return num;
    }
}
