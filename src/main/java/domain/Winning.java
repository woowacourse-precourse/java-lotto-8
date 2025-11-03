package domain;

import java.util.List;
import java.util.Set;

public class Winning {
    private final Set<Integer> numbers;
    private final int bonus;

    public Winning(List<Integer> numbers, int bonus) {
        this.numbers = Set.copyOf(numbers);
        this.bonus = bonus;
    }

    public Set<Integer> getNumbers() { return numbers; }
    public int getBonus() { return bonus; }
}