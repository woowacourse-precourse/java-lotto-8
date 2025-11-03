package lotto.domain;

import java.util.List;
import java.util.stream.Collectors;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    @Override
    public String toString() {
        return numbers.toString();
    }

//    public Lotto create() {
//        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
//        return new Lotto(numbers);
//    }

    // 한 줄 당 매치되는 개수 반환
    public Rank matchOther(Lotto otherLotto, int bonusNumber) {

        long matchCount = numbers.stream()
                .filter(otherLotto.getNumbers()::contains)
                .count();

        boolean hasBonus = numbers.contains(bonusNumber);

        if (matchCount == 6) return Rank.SIX;
        if (matchCount == 5 && hasBonus) return Rank.FIVE_BONUS;
        if (matchCount == 5) return Rank.FIVE;
        if (matchCount == 4) return Rank.FOUR;
        if (matchCount == 3) return Rank.THREE;
        return Rank.OTHERS;
    }
}
