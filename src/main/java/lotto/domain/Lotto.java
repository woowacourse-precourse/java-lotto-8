package lotto.domain;

import lotto.constant.CommonConstant;
import lotto.constant.LottoConstant;
import lotto.dto.LottoMatchInfo;

import java.util.List;
import java.util.stream.Collectors;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        validateDuplication(numbers);
        this.numbers = numbers;
    }

    public LottoMatchInfo countMatchedNumber(Lotto winningLotto, Integer bonusNumber){
        return new LottoMatchInfo(countEquals(winningLotto), contains(bonusNumber));
    }

    @Override
    public String toString(){
        return String.format("[%s]", numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(CommonConstant.LOTTO_NUMBER_DELIMITER)));
    }

    private int countEquals(Lotto winningLotto){
        return (int) numbers.stream()
                .filter(winningLotto::contains)
                .count();
    }

    private boolean contains(Integer targetNumber){
        return numbers.stream()
                .anyMatch(targetNumber::equals);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LottoConstant.MAX_NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private static void validateDuplication(List<Integer> numbers){
        if(numbers.size() != numbers.stream().distinct().count()){
            throw new IllegalArgumentException("중복된 숫자가 존재합니다!");
        }
    }
}
