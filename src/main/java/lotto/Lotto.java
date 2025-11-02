package lotto;

import java.util.List;
import java.util.StringJoiner;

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
    }

    // 로또 번호 문자열 메서드
    public String printNumbers() {
        StringBuilder sb = new StringBuilder();
        StringJoiner joiner = new StringJoiner(", ");
        sb.append("[");
        for (int i = 0; i < numbers.size(); i++) {
            joiner.add(numbers.get(i).toString());
        }
        sb.append(joiner.toString());
        sb.append("]");

        return sb.toString();
    }

    // 당첨 번호와 대조 메서드
    public Rank compare(List<Integer> winningNumbers, int bonusNumber) {
        int count = 0;
        boolean hasBonus = false;

        for (int i = 0; i < numbers.size(); i++) {
            if (winningNumbers.contains(numbers.get(i))) {
                count++;
            }
        }

        if (numbers.contains(bonusNumber)) {
            hasBonus = true;
        }

        return Rank.valueOf(count, hasBonus);
    }
}
