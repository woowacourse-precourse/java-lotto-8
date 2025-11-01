package lotto.model;

import java.util.List;

public class Lotto {
    private static final int LOTTO_SIZE = 6;
    
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplicate(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private void validateRange(List<Integer> numbers) {
        LottoNumberValidator.validateRange(numbers);
    }

    // 중복 검증: Set과 같은 크기인지 확인하여 중복 여부 판단
    private void validateDuplicate(List<Integer> numbers) {
        LottoNumberValidator.validateDuplicate(numbers, "[ERROR] 로또 번호에 중복된 숫자가 있습니다.");
    }

    // 당첨 번호와 일치하는 개수를 반환
    public int getMatchCount(List<Integer> winningNumbers) {
        return (int) numbers.stream()
                .filter(winningNumbers::contains)
                .count();
    }

    // 보너스 번호 포함 여부 확인
    public boolean containsBonusNumber(int bonusNumber) {
        return numbers.contains(bonusNumber);
    }

    // 로또 번호를 오름차순으로 정렬하여 반환
    public List<Integer> getSortedNumbers() {
        return numbers.stream()
                .sorted()
                .toList();
    }
}
