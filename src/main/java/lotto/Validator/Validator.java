package lotto.Validator;

import java.util.Arrays;
import lotto.Error.Errorcode;
import lotto.Framework.Component;

@Component
public class Validator {

    public int inputPurchaseAmount(String inputPrice) {
        int price;
        try {
            price = Integer.parseInt(inputPrice);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Errorcode.INVALID_PRICE.getMessage());
        }

        if (price <= 0) {
            throw new IllegalArgumentException(Errorcode.INVALID_PRICE.getMessage());
        }

        if (price % 1000 != 0) {
            throw new IllegalArgumentException(Errorcode.NOT_SEPERATED_BY_THOUSAND.getMessage());
        }
        return price;
    }

    public int[] inputNumberList(String numberList) {
        int[] numbers = parseNumbers(numberList);
        validateSize(numbers);
        validateDuplicates(numbers);
        validateRange(numbers);
        return numbers;
    }

    private int[] parseNumbers(String numberList) {
        String[] numList = numberList.split(",");
        try {
            return Arrays.stream(numList)
                    .mapToInt(Integer::parseInt)
                    .toArray();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Errorcode.INVALID_NUMBER_LIST.getMessage());
        }
    }

    private void validateSize(int[] numbers) {
        if (numbers.length != 6) {
            throw new IllegalArgumentException(Errorcode.INVALID_NUMBER_LIST_LENGTH.getMessage());
        }
    }

    private void validateDuplicates(int[] numbers) {
        if (Arrays.stream(numbers).distinct().count() != numbers.length) {
            throw new IllegalArgumentException(Errorcode.DUPLICATED_NUMBER_LIST.getMessage());
        }
    }

    private void validateRange(int[] numbers) {
        for (int number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException(Errorcode.INVALID_LOTTO_NUMBER_RANGE.getMessage());
            }
        }
    }

    public int inputBonusNumber(String bonusNumber, int[] winningNumbers) {
        int bonusnum;
        try {
            bonusnum = Integer.parseInt(bonusNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Errorcode.INVALID_BONUS_NUM.getMessage());
        }

        if (bonusnum < 1 || bonusnum > 45) {
            throw new IllegalArgumentException(Errorcode.INVALID_LOTTO_NUMBER_RANGE.getMessage());
        }

        for (int winningNumber : winningNumbers) {
            if (winningNumber == bonusnum) {
                throw new IllegalArgumentException(Errorcode.DUPLICATED_BONUS_NUMBER.getMessage());
            }
        }
        return bonusnum;
    }
}
