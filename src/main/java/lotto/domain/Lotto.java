package lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
* 1. numbers 이외에 인스턴스 변수를 추가할 수 없으므로 로또 번호 생성은 Lotto 클래스에 만들수 없음. WHY? 로또 생성에 필요한 상수들을 final 상수로 선언할 수 없기 때문에
* 2. validate() 메서드는 로또 번호 갯수를 검증하는 함수임. 그렇다면, 자동 생성한 로또 번호가 아닌 사용자가 입력한 로또 번호를 검증함.
* 3. 그렇다면, Lotto 클래스가 사용자 입력 로또만을 위한 클래스라면 추가 기능 구현은 아래와 같이 해야함.
* 3-1. 로또 번호가 1 이상 45 이하의 숫자인지 검증
* 3-2. 6개의 번호가 중복이 있는지 검증
* 3-3. getNumbers() 함수?
* */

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
    // TODO: 추가 기능 구현
    public List<Integer> getNumbers(){
        return numbers;
    }
}
