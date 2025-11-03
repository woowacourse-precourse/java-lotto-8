package lotto.domain;

import java.util.List;



import java.util.*;


public class Lotto {
    private final List<Integer> numbers;


    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = sortCopy(numbers);
    }


    private void validate(List<Integer> numbers) {
        if (numbers == null) throw new IllegalArgumentException("[ERROR] 로또 번호가 없습니다.");
        if (numbers.size() != 6) throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        if (new HashSet<>(numbers).size() != 6) throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        numbers.forEach(this::validateRange);
    }


    private void validateRange(Integer n) {
        if (n == null) throw new IllegalArgumentException("[ERROR] 로또 번호는 null일 수 없습니다.");
        if (n < 1 || n > 45) throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이여야 합니다.");
    }


    private List<Integer> sortCopy(List<Integer> src) {
        List<Integer> copy = new ArrayList<>(src);
        Collections.sort(copy);
        return Collections.unmodifiableList(copy);
    }


    public List<Integer> numbers() {
        return numbers;
    }


    public long countMatch(Set<Integer> winning) {
        return numbers.stream().filter(winning::contains).count();
    }


    public boolean contains(int n) { return numbers.contains(n); }


    @Override public String toString() { return numbers.toString(); }
}