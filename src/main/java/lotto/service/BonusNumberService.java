package lotto.service;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;
import lotto.domain.WinningLotto;
import lotto.exception.DataTypeRangeException;
import lotto.util.BonusNumberValidator;

import static lotto.constant.MessageConstants.ASK_BONUS_NUMBER_ENTER;

public class BonusNumberService {
    public WinningLotto fetchValidatedBonus(Lotto winningLotto){
        while (true){
            try {
                System.out.println(ASK_BONUS_NUMBER_ENTER);
                String readLine = Console.readLine();
                BonusNumberValidator.validateBonusReadLine(readLine);
                int bonusNumber = validateParseNumber(readLine);
                return new WinningLotto(winningLotto, bonusNumber);
            } catch (IllegalArgumentException ex){
                System.out.println(ex.getMessage());
            }
        }
    }

    private int validateParseNumber(String readLine) {
        try {
            return Integer.parseInt(readLine);
        } catch (NumberFormatException e) {
            throw new DataTypeRangeException();
        }
    }
}
