package lotto.validator;

import static lotto.constants.ErrorMessage.*;
import static lotto.constants.LottoConstants.*;

public class PurchaseValidator {

    public static void validate(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(INVALID_PURCHASE_AMOUNT);
        }
    }
}