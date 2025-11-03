package lotto.model;

import java.util.List;

public class LottoValidator {

    public static void validateAmount(int amount) {
        if (!LottoConfig.DEFAULT.isValidPrice(amount)) {
            throw new IllegalArgumentException("[ERROR] 로또는 1장 이상 구매해주세요. 1장의 금액은 1,000원입니다.");
        }
    }

    public static void validateNumbers(List<Integer> numbers) {
        if (!LottoConfig.DEFAULT.isValidSize(numbers)) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 " + LottoConfig.DEFAULT.getSize() + "개여야 합니다.");
        }

        if (!LottoConfig.DEFAULT.isUnique(numbers)) {
            throw new IllegalArgumentException("[ERROR] 중복된 숫자가 있습니다.");
        }

        if (!LottoConfig.DEFAULT.isValidNumber(numbers)) {
            throw new IllegalArgumentException("[ERROR] 숫자의 범위는 1~45 입니다.");
        }
    }

    public static void validateBonusNumber(List<Integer> numbers, int bonusNumber) {
        if (!LottoConfig.DEFAULT.isValidNumber(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 숫자의 범위는 1~45 입니다.");
        }
        if (numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호에 중복 숫자가 있습니다.");
        }
    }

}
