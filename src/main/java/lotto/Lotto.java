package lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }

        boolean invalid = numbers.stream().anyMatch(n -> n < 1 || n > 45);
        if (invalid) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1~45 사이의 숫자여야 합니다.");
        }
    }

    public LottoRank checkNumber(List<Integer> winningNumbers, int bonus) {
        Set<Integer> winningNumbersSet = new HashSet<>(winningNumbers);
        long matchCount=this.numbers.stream().filter(winningNumbersSet::contains).count();

        boolean bonusMatched= this.numbers.contains(bonus);

        return LottoRank.of(matchCount,bonusMatched);

    }
    public void printNumbers(){
        System.out.println(this.numbers.stream().sorted().toList());
    }

}
