package lotto.domain;

import lotto.util.LottoNumberValidator;

import java.util.ArrayList;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = new ArrayList<>(numbers);
        this.numbers.sort(Integer::compare);
    }

    private void validate(List<Integer> numbers) {
        LottoNumberValidator.validateLottoNumber(numbers);
    }

    public boolean isContainNumber(Integer number){
        return numbers.contains(number);
    }

    public int countMatchNumbers(Lotto matchTarget){
        return (int) numbers.stream().filter(matchTarget::isContainNumber).count();
    }

    public Rank calculateRank(WinningLotto winningLotto){
        int matchCount = this.countMatchNumbers(winningLotto.getWinningNumbers());
        boolean bonus = this.isContainNumber(winningLotto.getBonusNumber());
        return Rank.of(matchCount, bonus);
    }

    public String getNumbersPrintFormat() {
        List<String> parsedNumbers = numbers.stream().map((number) -> Integer.toString(number)).toList();
        return "[" + String.join(", ", parsedNumbers) + "]";
    }
}
