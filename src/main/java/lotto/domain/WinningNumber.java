package lotto.domain;

import java.util.Arrays;
import java.util.List;

public class WinningNumber {
    private final Lotto winningNumber;

    private WinningNumber(Lotto winningNumber) {
        this.winningNumber = winningNumber;
    }

    public static WinningNumber from(String input) {
        try {
            List<LottoNumber> winningNumber = Arrays.stream(input.split(",", -1))
                    .map(Integer::parseInt)
                    .map(LottoNumber::from)
                    .toList();

            return new WinningNumber(Lotto.from(winningNumber));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자를 입력해야 합니다.", e);
        }
    }

    public boolean contains(LottoNumber bonusNumber) {
        return this.winningNumber.getNumbers().contains(bonusNumber);
    }

    public int countMatches(List<LottoNumber> numbers) {
        return (int) numbers.stream()
                .filter(number -> winningNumber.getNumbers().contains(number))
                .count();
    }
}
