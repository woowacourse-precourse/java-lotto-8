package lotto;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class WinningNumberInputFormatUtil {
    private static final String delimiter = ",";

    public static boolean checkValidation(String input) {
        validateNull(input);
        validateNumber(input);
        return true;
    }

    private static void validateNull(String input) {
        if (input == null) {
            throw new IllegalArgumentException("[Error] 로또 번호를 입력해주세요.");
        }
    }

    private static void validateNumber(String input) {
        List<String> lottoNumbers = extractLottoNumbers(input);
        try {
            List<Integer> parsedLottoNumbers = lottoNumbers.stream().map(Integer::parseInt).toList();
            validateDuplication(parsedLottoNumbers);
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

    private static List<String> extractLottoNumbers(String input) {
        List<String> numbers = Arrays.stream(input.split(delimiter)).toList();
        return numbers.stream().map(String::trim).toList();
    }
}
