package lotto.domain;

import lotto.view.ErrorMessage;

public class PurchaseAmount {
    private static final int UNIT = 1000;
    private static final int ZERO = 0;

    private final int value;

    public PurchaseAmount(String input)
    {
        this.value = parseAndValidate(input);
    }

    private int parseAndValidate(String input)
    {
        int result = parseInt(input);
        validateNegative(result);
        validateUnit(result);
        return result;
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

    private void validateNegative(int input)
    {
        if(input <= ZERO)
            throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() +
                    ErrorMessage.NEGATIVE.getMessage() +
                    ErrorMessage.ASKREPEAT.getMessage()
            );
    }

    private void validateUnit(int input)
    {
       if(input % UNIT != 0)
           throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() +
                   ErrorMessage.THOUSAND.getMessage() +
                   ErrorMessage.ASKREPEAT.getMessage()
           );
    }

    public int getLottoCount()
    {
        return value / UNIT;
    }

    public int getValue()
    {
        return value;
    }
}
