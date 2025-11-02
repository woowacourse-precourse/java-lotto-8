package lotto.view.inputview.bonusnumberinputview;

import lotto.view.exception.InputException;
import lotto.view.message.InputMessage;
import lotto.view.validate.InputValidate;
import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class ConsoleBonusNumberInputView implements BonusNumberInputView {
    @Override
    public int inputBonusNumber(List<Integer> lottoNumbers){
        System.out.println(InputMessage.BONUS_NUMBER_INPUT_MESSAE);
        String number = Console.readLine().trim();
        try{
            InputValidate.validateIsNumber(number);
            InputValidate.validateIsCorrectRange(number);
            InputValidate.validateDuplicateNumber(lottoNumbers,number);
        }catch(InputException e){
            System.out.println(e.getMessage());
            return inputBonusNumber(lottoNumbers);
        }
        return Integer.parseInt(number);
    }
}
