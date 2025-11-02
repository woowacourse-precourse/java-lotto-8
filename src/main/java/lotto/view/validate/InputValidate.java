package lotto.view.validate;

import lotto.view.exception.NotNumberInputException;

public class InputValidate {
    public static void validateIsNumber(String number) {
        for (int i = 0; i < number.length(); ++i) {
            if (number.charAt(i) < 48 || number.charAt(i) > 57) {
                throw new NotNumberInputException();
            }
        }
    }
}
