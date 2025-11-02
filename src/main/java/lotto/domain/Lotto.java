package lotto.domain;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {

    public static final int LOTTO_NUMBER_MIN = 1;
    public static final int LOTTO_NUMBER_MAX = 45;
    public static final int LOTTO_NUMBER_COUNT = 6;
    private final List<Integer> LottoNumbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        numbers.sort(Integer::compareTo);
        this.LottoNumbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 " + LOTTO_NUMBER_COUNT + "개여야 합니다.");
        }
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
        for (int number : numbers) {
            validateRange(number);
        }
    }

    private void validateRange(int number) {
        if (number < LOTTO_NUMBER_MIN || number > LOTTO_NUMBER_MAX) {
            throw new IllegalArgumentException(
                    "[ERROR] 로또 번호는 " + LOTTO_NUMBER_MIN + "부터 " + LOTTO_NUMBER_MAX + " 사이의 숫자여야 합니다.");
        }
    }

    public static Lotto parseToLotto(String numbers) {
        List<Integer> parsedNumbers = parseNumbers(numbers);
        return new Lotto(parsedNumbers);
    }

    private static List<Integer> parseNumbers(String numbers) {
        List<String> splitNumbers = List.of(numbers.split(",", -1));
        List<Integer> parsedNumbers = new ArrayList<>();

        for (String part : splitNumbers) {
            String trimmedPart = part.trim();
            validateNumberFormat(trimmedPart);
            parsedNumbers.add(Integer.parseInt(trimmedPart));
        }
        return parsedNumbers;
    }

    private static void validateNumberFormat(String part) {
        if (part.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 번호 입력 중 공백이 포함될 수 없습니다.");
        }
        try {
            Integer.parseInt(part);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자만 입력해야 합니다.");
        }
    }

    public List<Integer> getLottoNumbers() {
        return LottoNumbers;
    }

}
