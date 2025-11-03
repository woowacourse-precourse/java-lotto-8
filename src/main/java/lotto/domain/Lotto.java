package lotto.domain;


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
        if (!duplicateCheck(numbers)){
            throw new IllegalArgumentException("[ERROR] 중복된 숫자는 존재할 수 없습니다.");
        }
    }

    // TODO: 추가 기능 구현

    private boolean duplicateCheck(List<Integer> numbers){
        Set<Integer> duplicationCheckSet = new HashSet<>();
        for(int number : numbers){
            if(duplicationCheckSet.contains(number)){
                return false;
            }
            duplicationCheckSet.add(number);
        }
        return true;
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    @Override
    public String toString(){
        return numbers.toString();
    }
}
