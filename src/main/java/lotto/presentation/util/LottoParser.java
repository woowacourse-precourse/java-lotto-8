package lotto.presentation.util;

public class LottoParser {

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

}
