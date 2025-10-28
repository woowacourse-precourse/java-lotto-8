package lotto.domain;

import lotto.view.ErrorMessage;

import java.util.List;

public class BonusNumber
{
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private final int number;

    public BonusNumber(String input, WinningNumbers winningNumbers) {
        this.number = parseAndValidate(input, winningNumbers);
    }

    private int parseAndValidate(String input, WinningNumbers winningNumbers) {
        int number = parseInt(input);
        validateRange(number);
        validateNotDuplicate(number, winningNumbers);
        return number;
    }

    private int parseInt(String input)
    {
        try
        {
            return Integer.parseInt(input);
        }
        catch (NumberFormatException e)
        {
            throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() +
                    ErrorMessage.NOTINT.getMessage() +
                    ErrorMessage.ASKREPEAT.getMessage()
            );
        }
    }

    private void validateRange(int input)
    {
        if(input < MIN_NUMBER || input > MAX_NUMBER)
            throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() +
                    ErrorMessage.NOTINRANGE.getMessage() +
                    ErrorMessage.ASKREPEAT.getMessage()
            );
    }

    private void validateNotDuplicate(int bonus, WinningNumbers winningNumbers)
    {
        if (winningNumbers.getNumbers().contains(bonus)) {
            throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() +
                    ErrorMessage.DUPLICATIONBONUS.getMessage() +
                    ErrorMessage.ASKREPEAT.getMessage());
        }
    }

    public int getNumber()
    {
        return number;
    }
}
