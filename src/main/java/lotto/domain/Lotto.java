package lotto.domain;

import lotto.exception.CustomException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {

    private final static Integer LOTTO_START_NUMBER = 1;
    private final static Integer LOTTO_END_NUMBER = 45;
    private final static Integer LOTTO_MAX_LENGTH = 6;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        validateUnionNumber(numbers);
        validateOverNumber(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_MAX_LENGTH) {
            throw new CustomException("로또 번호는 6개여야 합니다.");
        }
    }

    private void validateUnionNumber(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new CustomException("로또 번호에 중복된 숫자가 있습니다.");
        }
    }

    private void validateOverNumber(List<Integer> numbers) {
        for (Integer number : numbers) {
            if (LOTTO_START_NUMBER > number || number > LOTTO_END_NUMBER) {
                throw new CustomException("로또 번호가 1 ~ 45 이내 값이여야 합니다.");
            }
        }
    }

    public int lottoNumberMatch(Lotto winningLottoNumber) {
        int matchNumber = 0;
        for (Integer myLottoNumber : this.numbers) {
            if (winningLottoNumber.numbers.contains(myLottoNumber)) {
                matchNumber++;
            }
        }
        return matchNumber;
    }

    public boolean lottoBonusContains(Integer bonus) {
        return this.numbers.contains(bonus);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
