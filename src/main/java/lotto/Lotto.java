package lotto;

import java.util.ArrayList;
import java.util.List;
import model.MatchManager;
import model.Validator;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LottoStaticNumber.LOTTO_SIZE.value()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 " + LottoStaticNumber.LOTTO_SIZE.value() + "개여야 합니다.");
        }
        Validator.validateNoDuplicateNumbers(numbers);
    }

    public Rank calculateRank(WinningNumbers winningNumbers) {
        int matchCount = MatchManager.countMatches(winningNumbers.numbers(), this.numbers);
        boolean bonusMatched = MatchManager.bonusMatch(winningNumbers.bonusNumber(), this.numbers);
        return Rank.of(matchCount, bonusMatched);
    }

    public long amount(WinningNumbers winningNumbers) {
        Rank rank = calculateRank(winningNumbers);
        return rank.prize();
    }

    @Override
    public String toString() {
        return numbers.stream()
                .sorted()
                .map(String::valueOf)
                .collect(java.util.stream.Collectors.joining(", ", "[", "]"));
    }
}
