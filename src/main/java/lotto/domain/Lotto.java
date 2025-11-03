package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Arrays;
import java.util.List;

public class Lotto {
    private static final String ERROR_INVALID_LOTTO_NUMBER_COUNT = "로또 번호는 %d개여야 합니다.";
    private static final String ERROR_DUPLICATE_LOTTO_NUMBER = "로또 번호는 중복일 수 없습니다.";
    private static final String ERROR_INVALID_NUMBER_FORMAT = "숫자를 입력해야 합니다.";

    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;
    private static final String DELIMITER = ",";

    private final List<LottoNumber> numbers;

    private Lotto(List<LottoNumber> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public static Lotto from(List<LottoNumber> numbers) {
        return new Lotto(numbers);
    }

    public static Lotto fromInput(String input) {
        try {
            List<LottoNumber> lottoNumbers = Arrays.stream(input.split(DELIMITER, -1))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .map(LottoNumber::from)
                    .toList();

            return from(lottoNumbers);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_INVALID_NUMBER_FORMAT, e);
        }
    }

    public static Lotto generateRandomLotto() {
        List<LottoNumber> numbers = Randoms.pickUniqueNumbersInRange(
                        MIN_LOTTO_NUMBER, MAX_LOTTO_NUMBER, LOTTO_NUMBER_COUNT).stream()
                .map(LottoNumber::from)
                .toList();

        return from(numbers);
    }

    public List<LottoNumber> getNumbers() {
        return List.copyOf(numbers);
    }

    private void validate(List<LottoNumber> numbers) {
        validateNumberCount(numbers);
        validateUniqueNumbers(numbers);
    }

    private void validateNumberCount(List<LottoNumber> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(String.format(ERROR_INVALID_LOTTO_NUMBER_COUNT, LOTTO_NUMBER_COUNT));
        }
    }

    private void validateUniqueNumbers(List<LottoNumber> numbers) {
        if (hasDuplicate(numbers)) {
            throw new IllegalArgumentException(ERROR_DUPLICATE_LOTTO_NUMBER);
        }
    }

    private static boolean hasDuplicate(List<LottoNumber> numbers) {
        return numbers.size() != numbers.stream()
                .distinct()
                .count();
    }
}
