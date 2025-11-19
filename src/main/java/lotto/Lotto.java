package lotto;

import java.util.List;

/**
 * Lotto 클래스
 * - 한 장의 로또를 의미
 * - LottoNumbers(Value Object)를 통해 불변성 보장
 */
public class Lotto {
    private static final int LOTTO_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final LottoNumbers lottoNumbers; // 불변 객체

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.lottoNumbers = new LottoNumbers(numbers);
    }

    /**
     * 번호 개수, 범위, 중복 검증
     */
    private void validate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        if (numbers.stream().anyMatch(num -> num < MIN_NUMBER || num > MAX_NUMBER)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (numbers.stream().distinct().count() != LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    public List<Integer> getNumbers() {
        return lottoNumbers.getNumbers();
    }

    @Override
    public String toString() {
        return lottoNumbers.toString();
    }
}