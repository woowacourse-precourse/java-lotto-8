package view;

import camp.nextstep.edu.missionutils.Console;
import constants.InputMessage;

import java.util.ArrayList;
import java.util.List;

public class InputView {
    public int receivePrice() {
        System.out.println(InputMessage.ENTER_PRICE_MESSAGE);

        int price;
        String userInput = Console.readLine();
        Console.close();

        checkIfBlank(userInput);
        checkIfNumber(userInput);

        userInput = userInput.strip();
        price = Integer.parseInt(userInput);
        return price;
    }

    public List<Integer> receiveWinningNumbers() {
        System.out.println(InputMessage.ENTER_WINNING_NUMBERS_MESSAGE);
        String userInput = Console.readLine();
        Console.close();

        return parseIntoWinningNumbers(userInput);
    }

    public int receiveBounusNumbers() {
        System.out.println(InputMessage.ENTER_BONUS_NUMBERS_MESSAGE);
        int bonusNumber;
        String userInput = Console.readLine();
        Console.close();

        checkIfBlank(userInput);
        checkIfNumber(userInput);

        userInput = userInput.strip();
        bonusNumber = Integer.parseInt(userInput);
        return bonusNumber;
    }

    private void checkIfNumber(String userInput) {
        try{
            Integer.parseInt(userInput);
        } catch (Exception e) {
            throw new IllegalArgumentException(InputMessage.INPUT_IS_NOT_INTEGER);
        }
    }

    private void checkIfBlank(String userInput) {
        String strippedInput = userInput.strip();
        if (strippedInput.isBlank()){
            throw new IllegalArgumentException(InputMessage.INPUT_CONTAINS_BLANKS);
        }
    }

    private List<Integer> parseIntoWinningNumbers(String userInput) {
        List<Integer> winningNumbers = new ArrayList<>();
        List<String> parsedInput = List.of(userInput.split(","));

        for (String number : parsedInput) {
            checkIfBlank(number);
            try {
                checkIfNumber(number.strip());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(InputMessage.WRONG_DELIMITER);
            }

            winningNumbers.add(Integer.parseInt(number.strip()));
        }

        return winningNumbers;
    }
}
