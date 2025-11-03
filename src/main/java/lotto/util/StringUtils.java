package lotto.util;

import java.util.ArrayList;
import java.util.List;

public class StringUtils {

    private static final String NUMBER_ERROR = "[ERROR] 숫자를 입력해 주세요.";
    private static final String FORMAT_ERROR = "[ERROR] 당첨 번호는 쉼표로 구분된 6개여야 합니다.";
    private static final String DUPLICATION_ERROR = "[ERROR] 중복된 숫자는 불가능 합니다.";

    public static int toInt(String value) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NUMBER_ERROR);
        }
    }

    public static List<Integer> toIntList(String str) {
        String[] values = str.split(",");
        if (values.length != 6) {
            throw new IllegalArgumentException(FORMAT_ERROR);
        }
        List<Integer> numbers = new ArrayList<Integer>();
        for (String value : values) {
            int number = toInt(value);
            ValidationUtils.validateNumberRange(number);
            if (numbers.contains(number)) {
                throw new IllegalArgumentException(FORMAT_ERROR);
            }
            numbers.add(number);
        }
        return numbers;
    }
}
