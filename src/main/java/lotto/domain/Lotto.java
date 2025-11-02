package lotto.domain;

import java.util.ArrayList;
import java.util.List;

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
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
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
            parsedNumbers.add(Integer.parseInt(trimmedPart));
        }
        return parsedNumbers;
    }

    public List<Integer> getLottoNumbers() {
        return LottoNumbers;
    }

}
