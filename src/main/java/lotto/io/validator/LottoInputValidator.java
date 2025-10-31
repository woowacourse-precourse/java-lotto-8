package lotto.io.validator;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import static lotto.io.constant.ErrorMessage.*;
import static lotto.io.constant.LottoUnit.LOTTO_LENGTH;
import static lotto.io.constant.LottoUnit.LOTTO_PRICE;
import static lotto.lottogenerator.LottoNumbersGenerator.END;
import static lotto.lottogenerator.LottoNumbersGenerator.START;

public class LottoInputValidator {

    public int validatePayment(String paymentInput) {
        int paymentAmount = parsePositiveInteger(paymentInput);
        if (paymentAmount % LOTTO_PRICE.getUnit() != 0) {
            throw new IllegalArgumentException(UNIT_ERROR.getMessage());
        }
        return paymentAmount;
    }

    public Set<Integer> validateLottoNumbers(String lottoNumbersInput) {
        try {
            String[] lottoNumbers = lottoNumbersInput.split(",");
            Set<Integer> unorderedLottoNumbers = Arrays.stream(lottoNumbers)
                    .map(this::parsePositiveInteger)
                    .peek(LottoInputValidator::checkLottoNumberRange)
                    .collect(Collectors.toSet());
            if (unorderedLottoNumbers.size() != LOTTO_LENGTH.getUnit())
                throw new IllegalArgumentException(NUMBER_DUPLICATED_ERROR.getMessage());
            return unorderedLottoNumbers;
        } catch (Exception e) {
            throw new IllegalArgumentException(SEPARATOR_ERROR.getMessage());
        }
    }

    public int validateBonusNumber(String bonusNumberInput, Set<Integer> myLottoNumbers) {
        int bonusNumber = parsePositiveInteger(bonusNumberInput);
        checkLottoNumberRange(bonusNumber);
        if(myLottoNumbers.contains(bonusNumber))
            throw new IllegalArgumentException(INVALID_BONUS_NUMBER.getMessage());
        return bonusNumber;
    }

    private static void checkLottoNumberRange(Integer num) {
        if ((num < START || num > END))
            throw new IllegalArgumentException(RANGE_ERROR.getMessage());
    }

    private int parsePositiveInteger(String input) {
        try {
            int num = Integer.parseUnsignedInt(input);
            if (num < START)
                throw new IllegalArgumentException(NON_POSITIVE_ERROR.getMessage());
            return num;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NON_POSITIVE_ERROR.getMessage());
        }
    }

}
