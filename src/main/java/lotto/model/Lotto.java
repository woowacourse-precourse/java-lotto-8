package lotto.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lotto.enums.LottoRank;
import lotto.validator.LottoValidator;

public class Lotto {
    private final List<Integer> numbers;

    private Lotto(List<Integer> numbers) {
        LottoValidator.getInstance().validate(numbers);
        List<Integer> mutableNumbers = new ArrayList<>(numbers);
        Collections.sort(mutableNumbers);
        this.numbers = mutableNumbers;
    }

    public List<Integer> getLottoNumberList() {
        return Collections.unmodifiableList(numbers);
    }

    public LottoRank matchingRank(final List<Integer> winningList, final int bonusNumber) {
        long matchCount = countWinningNumbers(winningList);
        boolean bonusMatched = matchBonusNumber(bonusNumber);
        return LottoRank.of(matchCount, bonusMatched);
    }

    private boolean matchBonusNumber(final int bonusNumber) {
        return numbers.contains(bonusNumber);
    }

    private long countWinningNumbers(final List<Integer> winningList) {
        return numbers.stream()
                .filter(winningList::contains)
                .count();
    }

    public static Lotto of(final List<Integer> numbers) {
        return new Lotto(numbers);
    }
}