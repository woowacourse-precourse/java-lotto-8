package lotto;

import lotto.domain.LottoGameRules;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 로또 한 장을 나타내는 도메인 클래스.
 * 로또 번호의 유효성 검사와 정렬을 책임진다.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.11.03
 */
public class Lotto {
    private final List<Integer> numbers;

    /**
     * 주어진 번호 목록으로 로또를 생성한다.
     * 생성 시 번호의 유효성을 검사하고 오름차순으로 정렬한다.
     *
     * @param numbers 로또 번호 목록
     * @throws IllegalArgumentException 로또 번호가 유효하지 않을 경우
     */
    public Lotto(List<Integer> numbers) {
        validate(numbers);
        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        Collections.sort(sortedNumbers);
        this.numbers = sortedNumbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LottoGameRules.NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        if (numbers.stream().distinct().count() != LottoGameRules.NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
        if (numbers.stream().anyMatch(number -> number < LottoGameRules.MIN_NUMBER || number > LottoGameRules.MAX_NUMBER)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    /**
     * 로또의 번호 목록을 반환한다.
     *
     * @return 정렬된 로또 번호 목록
     */
    public java.util.List<Integer> getNumbers() {
        return numbers;
    }
}
