package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import lotto.global.Validator;

public class InputView {

    public int readLottoPurchaseAmount() {
        String input = Console.readLine();
        Validator.validateNotNullOrBlank(input);
        Validator.validateConvertibleToInteger(input);

        int lottoPurchaseAmount = Integer.parseInt(input);
        Validator.validatePurchaseAmount(lottoPurchaseAmount);
        Validator.validateDivisibleBy1000(lottoPurchaseAmount);

        return lottoPurchaseAmount;
    }

    public List<Integer> readPrizeNumbers() {
        String input = Console.readLine();
        Validator.validateNotNullOrBlank(input);

        List<String> candidates = Arrays.stream(input.split(","))
                .toList();

        Validator.validatePrizeNumbersStringCount(candidates);
        for (String candidate : candidates) {
            Validator.validateConvertibleToInteger(candidate);
            int prizeNumber = Integer.parseInt(candidate);
            Validator.validateNumberInLottoRange(prizeNumber);
        }

        return candidates.stream()
                .map(Integer::parseInt)
                .toList();
    }

    public int readBonusNumber(List<Integer> prizeNumbers) {
        String input = Console.readLine();
        Validator.validateNotNullOrBlank(input);
        Validator.validateConvertibleToInteger(input);

        int bonusNumber = Integer.parseInt(input);
        Validator.validateNumberInLottoRange(bonusNumber);
        Validator.validateBonusNumberNotDuplicated(prizeNumbers, bonusNumber);

        return bonusNumber;
    }
}
