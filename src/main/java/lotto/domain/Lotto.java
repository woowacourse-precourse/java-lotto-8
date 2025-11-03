package lotto.domain;

import java.util.Collections;
import java.util.List;

/**
 * 로또 1장을 나타낸다.
 * 로또는 1부터 45까지 숫자 중 중복되지 않는 숫자 6개로 구성된다.
 */
public class Lotto {

    private final List<Integer> numbers;

    private Lotto(List<Integer> numbers) {
        this.numbers = List.copyOf(numbers);
    }

    /**
     * 숫자 목록으로 로또 생성한다.
     * 숫자는 정확히 6개여야하며, 1부터 45사이의 중복되지 않는 숫자여야 한다.
     *
     * @param numbers 로또 번호 목록
     * @return 새 로또 인스턴스
     * @throws IllegalArgumentException 숫자가 6개가 아닌 경우 예외 처리
     * @throws IllegalArgumentException 숫자가 1~45 사이가 아닌 경우 예외 처리
     * @throws IllegalArgumentException 중복된 숫자가 있는 경우 예외 처리
     */
    public static Lotto from(List<Integer> numbers) {
        LottoValidator.validate(numbers);
        return new Lotto(numbers);
    }

    /**
     * 다른 로또와 일치하는 번호의 개수를 세어 반환한다.
     *
     * @param lotto 비교할 로또
     * @return 일치하는 번호 개수
     */
    public int countMatchingNumbers(Lotto lotto) {
        return (int) this.numbers.stream()
                                 .filter(lotto.numbers::contains)
                                 .count();
    }

    /**
     * 로또가 특정 번호를 포함하는지 확인한다.
     *
     * @param number 확인할 번호
     * @return 포함하고 있으면 true, 없으면 false 반환
     */
    public boolean hasNumber(int number) {
        return numbers.contains(number);
    }

    public List<Integer> getLottoNumbers() {
        return Collections.unmodifiableList(numbers);
    }
}
