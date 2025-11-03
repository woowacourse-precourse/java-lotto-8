package lotto.Model.Validator;

import lotto.Model.Exception.ErrorType;
import lotto.Model.Constants.LottoConstants;

public class LottoValidator {

    private static final int REMAINDER = 0;
    private static final int UNIT_PRICE = 1000;

    private static final String INVALID_VALUE = "0";

    public static void validateLottoPrice(String lottoPrice){
        validateIsEmpty(lottoPrice);
        validateIsNumeric(lottoPrice);
        validateDivisibleByThousand(lottoPrice);
        validateIsZero(lottoPrice);
    }

    private static void validateDivisibleByThousand(String input){
        int lottoPrice = Integer.parseInt(input);

        if (lottoPrice % UNIT_PRICE != REMAINDER){
            throw new IllegalArgumentException(ErrorType.INVALID_PURCHASE_PRICE_UNIT.getMessage());
        }
    }

    private static void validateIsNumeric(String input){
        if (!input.matches(LottoConstants.NUMBER_REGEX)){
            throw new IllegalArgumentException(ErrorType.INVALID_PURCHASE_PRICE_FORMAT.getMessage());
        }
    }

    private static void validateIsEmpty(String input){
        if (input.isBlank()){
            throw new IllegalArgumentException(ErrorType.EMPTY_PURCHASE_PRICE.getMessage());
        }
    }

    private static void validateIsZero(String input){
        if (input.equals(INVALID_VALUE)){
            throw new IllegalArgumentException(ErrorType.INVALID_PURCHASE_RANGE.getMessage());
        }
    }

}
