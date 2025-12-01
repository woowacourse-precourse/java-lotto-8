package controller;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static LottoConstant.LottoConstantNumber.*;

public class InputHandler {

    // 입력 금액 검증 메소드

    public int validateMoneyOnlyNumber(String money) {
        try {
            return Integer.parseInt(money);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력해 주세요.");
        }
    }

    private void validateMoneyAmount(int amount) {
        if (amount <= MIN_AMOUNT || amount % MAX_AMOUNT != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위의 양수여야 합니다.");
        }
    }

    public int validateMoney(String moneyStr) {
        int moneyInt = validateMoneyOnlyNumber(moneyStr);
        validateMoneyAmount(moneyInt);
        return moneyInt;
    }

    // 당첨 번호 검증 메소드

    public void validateLottoNumberFormat(String input) {
        if (!input.matches("[0-9,\\s]+")) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호 입력시 숫자와 쉼표로 구성되어야 합니다.");
        }
    }

    public void validateLottoNumberBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 입력값을 입력하셔야 합니다.");
        }
    }

    public List<Integer> validateNumberCount(String input) {
        List<Integer> numbers = Arrays.stream(input.split(",")).map(String::trim).map(Integer::parseInt).collect(Collectors.toList());

        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호 입력시 숫자는 6개로 구성되어야 합니다.");
        }
        return numbers;
    }

    public void validateNumberRange(List<Integer> numbers) {
        for (int n : numbers) {
            if (n < MIN_NUMBER || n > MAX_NUMBER) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1~45 범위의 숫자여야 합니다.");
            }
        }
    }

    public void validateNumberDuplicate(List<Integer> numbers) {
        long distinctCount = numbers.stream().distinct().count();
        if (distinctCount != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 서로 다른 6개 숫자여야 합니다.");
        }
    }

    public List<Integer> validateNumbers(String input) {
        validateLottoNumberBlank(input);
        validateLottoNumberFormat(input);
        List<Integer> numbers = validateNumberCount(input);
        validateNumberRange(numbers);
        validateNumberDuplicate(numbers);
        return numbers;
    }

    // 보너스 번호 검증 메소드

    public int validateBonusOnlyOne(String input) {
        try {
            String trimmed = input.trim();
            return Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자 하나만 입력해 주세요.");
        }
    }

    public void validateBonusRange(int bonus) {
        if (bonus < MIN_NUMBER || bonus > MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45 범위의 숫자여야 합니다.");
        }
    }

    public void validateBonusNotDuplicateLottoNumbers(int bonus, List<Integer> LottoNumbers) {
        if (LottoNumbers.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호와 보너스 번호는 달라야 합니다.");
        }
    }

    public int validateBonus(String input, List<Integer> LottoNumbers) {
        int bonus = validateBonusOnlyOne(input);
        validateBonusRange(bonus);
        validateBonusNotDuplicateLottoNumbers(bonus, LottoNumbers);
        return bonus;
    }
}
