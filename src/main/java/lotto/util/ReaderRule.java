package lotto.util;

import lotto.error.ErrorCode;
import lotto.error.UtilException;

public enum ReaderRule {

    PURCHASE_AMOUNT( "^([0-9]*0{3})|0$", "구매비용"),
    WINNING_NUMBER("^([0-9]{1,2},){5}([0-9]{1,2})$", "당첨번호"),
    BONUS_NUMBER( "^[0-9]{1,2}$", "보너스번호") ;

    private final String ruleRegex;
    private final String name;

    ReaderRule(String ruleRegex, String name) {
        this.ruleRegex = ruleRegex;
        this.name = name;
    }

    public void validate(String input) {
        if(!input.matches(ruleRegex)) {
            throw new UtilException(
                    String.format("%s : %s",
                            ErrorCode.INVALID_INPUT_FORMAT.getMessage(), name)
            );
        }
    }

}

