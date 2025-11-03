package lotto.lotto.entity;

import java.util.List;
import java.util.Objects;
import lotto.common.exception.LottoException;
import lotto.lotto.response.AnswerResponse;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = List.copyOf(numbers);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw LottoException.LOTO_SIZE_IS_NOT_6.makeException();
        }
        if (numbers.size() != numbers.stream().distinct().count()) {
            throw LottoException.DUPLICATE_LOTTO_NUMBERS.makeException();
        }
    }

    public LottoResult calculateLottoWinningResult(AnswerResponse answer) {
        int correctWinningCount = 0;
        boolean isCorrectBonusNumber = false;
        for (Integer winningNumber : answer.winningNumbers()) {
            if (numbers.contains(winningNumber)) {
                correctWinningCount++;
            }
        }

        if (numbers.contains(answer.bonusNumber())) {
            isCorrectBonusNumber = true;
        }

        return LottoWinningResult.calcualteLottoResult(
                LottoWinningResult.of(correctWinningCount, isCorrectBonusNumber));
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Lotto lotto = (Lotto) o;
        return Objects.equals(numbers, lotto.numbers);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numbers);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }

}
