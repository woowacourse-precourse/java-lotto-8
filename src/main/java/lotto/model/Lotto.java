package lotto.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Lotto {
    private static final int LOTTO_SIZE = 6;
    private static final int LOTTO_MIN = 1;
    private static final int LOTTO_MAX = 45;
    private final List<Integer> numbers; //불변 속성

    public Lotto(List<Integer> numbers) {//생성자?
        validateSize(numbers);
        validateDuplicate(numbers);
        validateRange(numbers);
        this.numbers = new ArrayList<>(numbers); //방어적 복사....이거 테스트코드 짜야됨...순서는 검증 후!
    }

    private void validateRange(List<Integer> numbers) {
        for(int number : numbers) {
            if(number<LOTTO_MIN||number>LOTTO_MAX) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1~45 사이여야 합니다.");
            }
        }
    }
    private void validateSize(List<Integer> numbers) {
        //중복 제거
        if (numbers.size() != LOTTO_SIZE) { //매직 넘버화
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }
    private void validateDuplicate(List<Integer> numbers) {
        if(new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 중복된 번호가 있습니다.");
        }
    }

    public boolean contains(int bonusNumber) {
        return numbers.contains(bonusNumber);
    }

    public int countMatch(Lotto other) {  //일치하는 개수 반환
        int count = 0;
        for(int i : numbers){
            if(other.numbers.contains(i)) {
                count++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
