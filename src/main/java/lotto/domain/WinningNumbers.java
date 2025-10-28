package lotto.domain;

import lotto.view.ErrorMessage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class WinningNumbers
{
    private static final int LOTTO_NUMBER_LENGTH = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final String SEPARATION = ",";

    private final List<Integer> numbers;

    public WinningNumbers(String input)
    {
        this.numbers = parseAndValidate(input);
    }

    private List<Integer> parseAndValidate(String input) {
        List<Integer> numbers = parseNumbers(input);
        validateSize(numbers);
        validateRange(numbers);
        validateDuplication(numbers);
        return numbers;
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

    private List<Integer> parseNumbers(String inputs)
    {
        return changeStringtoInt(inputs.split(SEPARATION));
    }

    private List<Integer> changeStringtoInt(String[] inputs)
    {
        List<Integer> result = new ArrayList<>();
        for (String input : inputs)
        {
            result.add(parseInt(input));
        }
        return result;
    }

    private void validateSize(List<Integer> input)
    {
        if(input.size() != LOTTO_NUMBER_LENGTH)
            throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() +
                    ErrorMessage.NOTSIX.getMessage() +
                    ErrorMessage.ASKREPEAT.getMessage()
            );
    }

    private void validateRange(List<Integer> inputs)
    {
        for(int input : inputs)
        {
            if(input < MIN_NUMBER || input > MAX_NUMBER)
                throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() +
                        ErrorMessage.NOTINRANGE.getMessage() +
                        ErrorMessage.ASKREPEAT.getMessage()
                );
        }
    }

    private void validateDuplication(List<Integer> inputs)
    {
        HashSet<Integer> uniqueNumbers = new HashSet<>(inputs);
        if(uniqueNumbers.size() != LOTTO_NUMBER_LENGTH)
            throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() +
                    ErrorMessage.DUPLICATION.getMessage() +
                    ErrorMessage.ASKREPEAT.getMessage()
            );
    }

    public List<Integer> getNumbers()
    {
        return new ArrayList<>(numbers);
    }
}
