package lotto.lotto;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lotto.error.LottoException;
import lotto.game.Money;
import lotto.error.ErrorCode;

public class Lotto {

    public static final Money PRICE = new Money(1_000);
    public static final Integer MIN_VALUE = 1;
    public static final Integer MAX_VALUE = 45;
    public static final Integer NUMBER_COUNT = 6;

    private final List<Integer> numberList;

    public Lotto(List<Integer> numberList) {
        validate(numberList);
        this.numberList = new ArrayList<>(numberList);
    }

    public LottoRank getRank(WinningLotto winningLotto) {
        Set<Integer> winningNumberSet = new HashSet<>(
                winningLotto.getWinningNumberList());

        int matchCount = Long.valueOf(
                numberList.stream()
                        .filter(winningNumberSet::contains)
                        .count()
        ).intValue();
        boolean isBonus = numberList.contains(
                winningLotto.getBonusNumber());

        return LottoRank.of(matchCount, isBonus);
    }

    @Override
    public String toString() {
        numberList.sort(Integer::compareTo);

        return numberList.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", ", "[", "]"));
    }

    private void validate(List<Integer> numberList) {
        validateSize(numberList);
        validateDuplicate(numberList);
        numberList.forEach(this::validateValidNumber);
    }

    private void validateDuplicate(List<Integer> numberList) {
        Set<Integer> validateSet = new HashSet<>(numberList);
        if (validateSet.size() != NUMBER_COUNT) {
            throw new LottoException(ErrorCode.DUPLICATE_LOTTO_NUMBER);
        }
    }

    private void validateValidNumber(Integer number) {
        if (number < MIN_VALUE || number > MAX_VALUE) {
            throw new LottoException(ErrorCode.LOTTO_NUMBER_OUT_OF_RANGE);
        }
    }

    private void validateSize(List<Integer> numberList) {
        if (numberList.size() != NUMBER_COUNT) {
            throw new LottoException(ErrorCode.INVALID_LOTTO_NUMBER_COUNT);
        }
    }

}
