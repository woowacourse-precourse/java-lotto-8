package lotto.domain;

import lotto.view.ErrorMessage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    private static final int LOTTO_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    public Lotto(List<Integer> numbers)
    {
        validate(numbers);
        this.numbers = sortNumbers(numbers);
    }

    private void validate(List<Integer> numbers)
    {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplication(numbers);
    }

    //번호 갯수 검증
    private void validateSize(List<Integer> numbers)
    {
        if (numbers.size() != LOTTO_SIZE)
        {
            throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() +
                    ErrorMessage.NOTSIX.getMessage()
            );
        }
    }

    //범위 검증
    private void validateRange(List<Integer> numbers)
    {
        for (int number : numbers)
        {
            if (number < MIN_NUMBER || number > MAX_NUMBER)
            {
                throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() +
                        ErrorMessage.NOTINRANGE.getMessage()
                );
            }
        }
    }

    //중복 검증
    private void validateDuplication(List<Integer> numbers)
    {
        if (new HashSet<>(numbers).size() != numbers.size())
        {
            throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() +
                    ErrorMessage.DUPLICATION.getMessage()
            );
        }
    }

    //List 정렬
    private List<Integer> sortNumbers(List<Integer> numbers)
    {
        List<Integer> sorted = new ArrayList<>(numbers);
        Collections.sort(sorted);
        return sorted;
    }

    //당첨 번호와 일치하는 수량 반환
    public int countMatches(Lotto winningLotto)
    {
        int count = 0;
        for (int number : this.numbers)
        {
            if (winningLotto.contains(number))
                count++;
        }
        return count;
    }

    public boolean contains(int number)
    {
        return this.numbers.contains(number);
    }

    //Getter
    public List<Integer> getNumbers()
    {
        return new ArrayList<>(numbers);
    }
}
