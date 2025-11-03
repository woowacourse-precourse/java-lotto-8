package lotto.domain.dto;

import java.util.List;

public class WinningNumbersDto {

    private final List<Integer> numbers;

    public WinningNumbersDto(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public List<Integer> getNumbers() {
        return this.numbers;
    }

}
