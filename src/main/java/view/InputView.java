package view;

import camp.nextstep.edu.missionutils.Console;
import constants.InputErrorMessage;

import java.util.ArrayList;
import java.util.List;

public class InputView {
    public int receivePrice() {
        int price;
        // 메세지 출력
        String userInput = Console.readLine();
        Console.close();

        checkIfBlank(userInput);
        checkIfNumber(userInput);

        userInput = userInput.strip();
        price = Integer.parseInt(userInput);
        return price;
    }

    public List<Integer> receiveWinningNumbers() {
        String userInput = Console.readLine();
        Console.close();

        List<Integer> winningNumbers = new ArrayList<>();
        List<String> parsedInput = List.of(userInput.split(","));

        for (String number : parsedInput) {
            checkIfBlank(number);
            try {
                checkIfNumber(number.strip());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(InputErrorMessage.WRONG_DELIMITER);
            }

            int newWinningNumber = Integer.parseInt(number.strip());
            winningNumbers.add(newWinningNumber);
        }

        return winningNumbers;
    }

    private void checkIfNumber(String userInput) {
        try{
            Integer.parseInt(userInput);
        } catch (Exception e) {
            throw new IllegalArgumentException(InputErrorMessage.INPUT_IS_NOT_INTEGER);
        }
    }

    private void checkIfBlank(String userInput) {
        String strippedInput = userInput.strip();
        if (userInput.isBlank()){
            throw new IllegalArgumentException(InputErrorMessage.INPUT_CONTAINS_BLANKS);
        }
    }

}
