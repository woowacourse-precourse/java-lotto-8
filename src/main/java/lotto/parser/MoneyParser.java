package lotto.parser;

import lotto.model.Money;
import lotto.util.InputValidator;

public class MoneyParser {
    public static Money parse(String raw) {
        String trimmed = InputValidator.checkBlank(raw, "구입 금액을 입력해 주세요.");
        int value = InputValidator.parseToInt(trimmed, "구입 금액은 정수만 입력 가능합니다.");
        return new Money(value);
    }
}
