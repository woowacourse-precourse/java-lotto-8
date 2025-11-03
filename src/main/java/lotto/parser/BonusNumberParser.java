package lotto.parser;

import java.util.List;
import lotto.util.InputValidator;

public class BonusNumberParser {

    public static int parse(String raw, List<Integer> winningNumbers) {
        String trimmed = InputValidator.checkBlank(raw, "보너스 번호를 입력해 주세요.");
        int bonus = InputValidator.parseToInt(trimmed, "보너스 번호는 정수만 입력 가능합니다.");
        InputValidator.validateRange(bonus, "보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        InputValidator.validateBonusDuplicate(bonus, winningNumbers, "보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        return bonus;
    }
}