package lotto.view;

import static lotto.view.resource.StringResources.INPUT_VIEW_NUMBER_SPLIT_SYMBOL;
import static lotto.view.resource.StringResources.INPUT_VIEW_QUESTION_BONUS_NUMBER;
import static lotto.view.resource.StringResources.INPUT_VIEW_QUESTION_PURCHASE_PRICE;
import static lotto.view.resource.StringResources.INPUT_VIEW_QUESTION_WINNING_NUMBER;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.view.validator.InputValidator;

public class InputView {

    public int readPurchaseAmount() {
        System.out.println(INPUT_VIEW_QUESTION_PURCHASE_PRICE.getMessage());
        String input = Console.readLine();
        InputValidator.validate(input);
        return Integer.parseInt(input);
    }

    public List<Integer> readWinningNumbers() {
        System.out.println(INPUT_VIEW_QUESTION_WINNING_NUMBER.getMessage());
        String input = Console.readLine();

        return Arrays.stream(input.split(INPUT_VIEW_NUMBER_SPLIT_SYMBOL.getMessage()))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    public int readBonusNumber() {
        System.out.println(INPUT_VIEW_QUESTION_BONUS_NUMBER.getMessage());
        String input = Console.readLine();
        InputValidator.validate(input);
        return Integer.parseInt(input);
    }

}
