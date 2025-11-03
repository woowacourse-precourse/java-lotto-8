package lotto;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class WinningNumberParser {

    public List<Integer> parseWinningNumber(String input) {
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 1~45 범위의 중복되지 않는 6개 숫자여야 합니다.");
        }
    }

    public int parseBonusNumber(String input) {
        parseString(input);

        int bonusNumber;
        try {
            bonusNumber = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보서스 숫자는 1~45 사이의 양수여야합니다.", e);
        }

        validateBonusNumber(bonusNumber);
        return bonusNumber;
    }

    private void parseString(String input) {
        if (input == null) {
            throw new IllegalArgumentException("[ERROR] 보너스 숫자가 null이면 안됩니다.");
        }
        if (input.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 보너스 숫자는 비어 있을 수 없습니다.");
        }
    }

    private void validateBonusNumber(int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] [ERROR] 보서스 숫자는 1~45 사이의 양수여야합니다");
        }
    }
}
