package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 구매한 로또 한 장을 표현한다.
 */
public class Lotto {
    private final List<Integer> numbers;

    /**
     * 주어진 번호 목록으로 로또를 생성한다.
     */
    public Lotto(List<Integer> numbers) {
        this.numbers = new ArrayList<>(numbers);
        validate(this.numbers);
        Collections.sort(this.numbers);
    }

    /**
     * 난수로 번호를 채운 로또를 생성한다.
     */
    public Lotto() {
        this.numbers = new ArrayList<>();
        RandomLotto();
    }

    /**
     * 1~45의 난수 6개를 추첨해 번호를 구성한다.
     */
    public void RandomLotto() {
        List<Integer> randomLottoNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        validate(randomLottoNumbers);
        numbers.clear();
        numbers.addAll(randomLottoNumbers);
        Collections.sort(numbers);
    }

    /**
     * 번호 개수와 중복·범위를 검증한다.
     */
    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        validateRange(numbers);
        validateDuplicate(numbers);
    }

    /**
     * 각 번호가 1~45 사이인지 확인한다.
     */
    private void validateRange(List<Integer> numbers) {
        for (int number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    /**
     * 중복된 번호가 있는지 검사한다.
     */
    private void validateDuplicate(List<Integer> numbers) {
        Set<Integer> distinct = new HashSet<>(numbers);
        if (distinct.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    /**
     * 번호를 수동으로 추가한다.
     */
    public void addNumber(int number) {
        if (numbers.size() >= 6) {
            throw new IllegalStateException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (numbers.contains(number)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
        numbers.add(number);
        Collections.sort(numbers);
    }

    /**
     * 인덱스 위치의 번호를 반환한다.
     */
    public int getNumber(int index) {
        return numbers.get(index);
    }

    /**
     * 특정 번호 포함 여부를 확인한다.
     */
    public boolean contains(int number) {
        return numbers.contains(number);
    }

    /**
     * 번호 목록을 읽기 전용으로 돌려준다.
     */
    public List<Integer> getNumbers() {
        return Collections.unmodifiableList(numbers);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
