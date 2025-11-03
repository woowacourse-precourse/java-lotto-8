package lotto.record;

import lotto.exception.Validator;

import java.util.List;

public record WinNumber(List<Integer> numbers,
                        int bonus) {
    public static WinNumber set(List<Integer> numbers, int bonus) {
        Validator.validateSize(numbers);
        return new WinNumber(numbers, bonus);
    }
}
