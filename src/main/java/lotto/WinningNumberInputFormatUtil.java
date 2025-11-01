package lotto;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class WinningNumberInputFormatUtil {
    private static final String DELIMITER = ",";
    private static final Integer MAX_THRESHOLD = 45;
    private static final Integer MIN_THRESHOLD = 1;
    private static final Integer LOTTO_NUMBER_SIZE = 6;

    public static List<Integer> parseLottoNumber(String input) {
        validateNull(input);
        return validateNumber(input);
    }

    private static void validateNull(String input) {
        if (input == null) {
            throw new IllegalArgumentException("[Error] 로또 번호를 입력해주세요.");
        }
    }

    private static List<Integer> validateNumber(String input) {
        List<String> lottoNumbers = extractLottoNumbers(input);
        try {
            List<Integer> parsedLottoNumbers = lottoNumbers.stream().map(Integer::parseInt).toList();
            validateDuplication(parsedLottoNumbers);
            validateRange(parsedLottoNumbers);
            validateSize(parsedLottoNumbers.size());
            return parsedLottoNumbers;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[Error] 로또 번호로 숫자를 입력해주세요.");
        }
    }

    private static void validateDuplication(List<Integer> lottoNumbers) {
        int lottoNumberSize = lottoNumbers.size();
        int noDuplicationSize = new HashSet<>(lottoNumbers).size();
        if (lottoNumberSize != noDuplicationSize) {
            throw new IllegalArgumentException("[Error] 로또 번호는 중복되면 안됩니다.");
        }
    }

    private static void validateRange(List<Integer> lottoNumbers) {
        List<Integer> sortedLottoNumbers = lottoNumbers.stream().sorted().toList();
        if (sortedLottoNumbers.getFirst() < MIN_THRESHOLD || sortedLottoNumbers.getLast() > MAX_THRESHOLD) {
            throw new IllegalArgumentException("[Error] 로또 번호는 1 - 45 사잇값 이어야 합니다.");
        }
    }

    private static void validateSize(int size) {
        if(size != LOTTO_NUMBER_SIZE) {
            throw new IllegalArgumentException("[Error] 로또 번호는 6개여야합니다.");
        }
    }

    private static List<String> extractLottoNumbers(String input) {
        List<String> numbers = Arrays.stream(input.split(DELIMITER)).toList();
        return numbers.stream().map(String::trim).toList();
    }
}
