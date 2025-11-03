package lotto;

import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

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

        boolean[] seen = new boolean[46]; // for numbers 1-45
        for (Integer number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
            if (seen[number]) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
            }
            seen[number] = true;
        }
    }

    public static List<List<Integer>> getLottoNums(Integer n){

        List<List<Integer>> lottoNums=new java.util.ArrayList<>();

        for(int i=0;i<n;i++){
            List<Integer> nums= Randoms.pickUniqueNumbersInRange(1,45,6);
            lottoNums.add(i,nums);
        }

        return lottoNums;
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    public int countMatches(Lotto winningLotto) {
        return (int) this.numbers.stream()
                .filter(winningLotto.getNumbers()::contains)
                .count();
    }
}