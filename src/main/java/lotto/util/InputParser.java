package lotto.util;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 사용자 입력의 형식 오류를 판별하는 클래스입니다.
 */
public class InputParser {
    /**
     * 로또 당첨 번호 입력의 유효성을 검증하는 정규식입니다.
     * 숫자와 쉼표로만 입력이 구성되어야 하기 때문에, 그 외 문자는 허용하지 않습니다.
     */
    private static final Pattern INVALID_PATTERN = Pattern.compile("[^,0-9]");

    /**
     * 단일 번호 입력의 유효성을 검증합니다.
     * 금액과 보너스 번호 입력이 이에 해당합니다.
     *
     * @param input 사용자에게 입력받은 단일 번호 문자열
     * @return 유효성 검증이 완료된 단일 번호
     * @throws IllegalArgumentException 숫자가 아닌 입력이 오는 경우 발생합니다.
     */
    public static int getSingleInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 입력은 단일 숫자로만 이루어져있어야합니다.");
        }
    }

    /**
     * 로또 당첨 번호 입력의 유효성을 검증합니다.
     *
     * @param input 사용자에게 입력받은 로또 당첨 번호 문자열
     * @return 유효성 검증이 완료된 로또 당첨 번호들
     * @throws IllegalArgumentException 숫자와 쉼표 외의 문자가 존재하는 경우, 쉼표의 잘못된 사용이 존재하는 경우 발생합니다.
     */
    public static List<Integer> getMultiInt(String input) {
        if (!validateFormat(input)) {
            throw new IllegalArgumentException("[ERROR] 입력은 숫자와 쉼표 구성만 허용합니다.");
        }
        if (!validateDelimiterUse(input)) {
            throw new IllegalArgumentException("[ERROR] 쉼표는 숫자 사이에 하나씩만 존재할 수 있습니다.");
        }
        return Arrays.asList(input.split(","))
                .stream()
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    private static boolean validateFormat(String input) {
        if (INVALID_PATTERN.matcher(input).find()) {
            return false;
        }
        return true;
    }

    private static boolean validateDelimiterUse(String input) {
        if (input.contains(",,") || input.startsWith(",") || input.endsWith(",")) {
            return false;
        }
        return true;
    }
}
