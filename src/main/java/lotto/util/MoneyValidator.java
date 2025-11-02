package lotto.util;

import lotto.exception.IncludeCharException;
import lotto.exception.InputBlankException;
import lotto.exception.MoneyUnitDivideException;
import lotto.exception.MoneyZeroException;

import static lotto.constant.Constants.LOTTO_PRICE;

public class MoneyValidator {
    public static void validateReadLine(String readline){
        checkBlack(readline);
        checkDigit(readline);
    }

    public static void validateMoney(int money){
        checkZero(money);
        checkDivideUnit(money);
    }


    private static void checkBlack(String readline){
        if(readline == null || readline.isBlank()){
            throw new InputBlankException();
        }
    }

    private static void checkDigit(String readline){
        for(int i = 0; i < readline.length(); i++){
            if(!Character.isDigit(readline.charAt(i))){
                throw new IncludeCharException();
            }
        }
    }

    private static void checkDivideUnit(int money){
        if(money % LOTTO_PRICE != 0){
            throw new MoneyUnitDivideException();
        }
    }

    private static void checkZero(int money){
        if(money == 0){
            throw new MoneyZeroException();
        }
    }
}
