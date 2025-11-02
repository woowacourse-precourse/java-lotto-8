package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.support.MoneyParser;
import lotto.support.MoneyValidator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {
    public static int readMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        // 여기서는 파싱만 호출. (재입력 루프/1000단위 검증은 다음 단계에서)
        int money = MoneyParser.parse(Console.readLine());
        MoneyValidator.validatePurchaseUnit(money);         // 1,000 단위/최소금액
        return money;
    }

    public static List<Integer> readList() {
        String input = Console.readLine(); // ex) [1, 2, 3, 4, 5, 6] ...

        List<Integer> numbers = Arrays.stream(input.split(",")) // 쉼표로 자르기
                .map(String::trim)        // 공백 제거
                .map(Integer::parseInt)   // 문자열 -> 정수
                .collect(Collectors.toList());

        return numbers;
    }

    private static IllegalArgumentException error(String msg) {
        return new IllegalArgumentException("[ERROR] " + msg);
    }
}
