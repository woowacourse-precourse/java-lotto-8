package lotto.presentation.util;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LottoParser {

    // 숫자 하나 입력했을 때 int로 바꿔주는 parser
    public static int stringToInt(String inputRaw) {

        // 값이 비어있지 않은 지 검증
        LottoInputValidator.validateNotEmpty(inputRaw);

        // 값이 숫자가 아닌 지 검증
        LottoInputValidator.validateNumeric(inputRaw);

        // 값이 int 범위를 넘어가지 않은 지 검증
        LottoInputValidator.validateIntRange(inputRaw);

        // 원본 입력값을 숫자로 변경, trim을 사용해 공백 제거한 후 입력
        int result = Integer.parseInt(inputRaw.trim());

        // 변경한 값이 음수나 0이 아닌지 검증
        LottoInputValidator.validatePositive(result);

        return result;
    }

    // ,를 기준으로 여러 숫자를 입력했을 때 값을 숫자로 바꿔주는 parser
    public static List<Integer> stringToIntegerList(String inputRaw) {
        LottoInputValidator.validateNotEmpty(inputRaw);

        return Arrays.stream(inputRaw.split(","))
                .map(String::trim)
                .map(LottoParser::stringToInt) // 기존 파서 재활용
                .collect(Collectors.toList());
    }

    // 숫자를 천 단위로 쪼개서 반환해주는 메서드
    public static String formatPrize(int amount) {
        return String.format("%,d", amount); // 1000단위 콤마
    }

}
