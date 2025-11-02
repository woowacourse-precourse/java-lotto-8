package lotto.service;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Money;
import lotto.exception.DataTypeRangeException;
import lotto.util.MoneyValidator;

import static lotto.constant.MessageConstants.ASK_COST_ENTER;

public class MoneyService {

    public Money fetchValidatedMoney(){
        while(true){
            try {
                System.out.println(ASK_COST_ENTER);
                String readLine = Console.readLine();
                MoneyValidator.validateReadLine(readLine);
                int money = parseMoneyStringToInt(readLine);
                return new Money(money);
            } catch (IllegalArgumentException ex){
                System.out.println(ex.getMessage());
            }
        }
    }

    public int parseMoneyStringToInt(String readLine){
        try{
            return Integer.parseInt(readLine);
        } catch (NumberFormatException e) {
            throw new DataTypeRangeException();
        }
    }
}
