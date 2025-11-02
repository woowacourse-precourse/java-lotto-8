package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private static final int LOTTO_SIZE = 6;
    private static final String INCORRECT_LOTTO_SIZE_ERROR = "[ERROR] 로또 번호는 6개여야 합니다.";
    private static final String DUPLICATED_LOTTO_NUMBER_ERROR = "[ERROR] 중복되는 번호는 입력할 수 없습니다.";

    private final List<LottoNumber> numbers;

    public Lotto(List<LottoNumber> lottoNumbers) {
        validateSize(lottoNumbers);
        validateDuplicated(lottoNumbers);
        this.numbers = lottoNumbers;
    }

    public static Lotto from(List<Integer> numbers) {
        return new Lotto(convertToLottoNumbers(numbers));
    }

    private void validateSize(List<LottoNumber> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(INCORRECT_LOTTO_SIZE_ERROR);
        }
    }

    private void validateDuplicated(List<LottoNumber> numbers) {
        Set<LottoNumber> nonDuplicatedNumbers = new HashSet<>(numbers);
        if (numbers.size() != nonDuplicatedNumbers.size()) {
            throw new IllegalArgumentException(DUPLICATED_LOTTO_NUMBER_ERROR);
        }
    }

    public List<LottoNumber> getNumbers() {
        return List.copyOf(numbers);
    }

    private static List<LottoNumber> convertToLottoNumbers(List<Integer> numbers) {
        return numbers.stream()
                .map(LottoNumber::new)
                .toList();
    }

    public boolean hasNumber(LottoNumber lottoNumber) {
        return numbers.contains(lottoNumber);
    }

    public int countMatchNumber(Lotto winnerNumber) {
        return (int) numbers.stream()
                .filter(winnerNumber.numbers::contains)
                .count();
    }
}
