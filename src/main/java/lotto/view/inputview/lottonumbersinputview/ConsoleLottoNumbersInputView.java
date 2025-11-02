package lotto.view.inputview.lottonumbersinputview;

import camp.nextstep.edu.missionutils.Console;
import lotto.view.exception.InputException;
import lotto.view.message.InputMessage;
import lotto.view.validate.InputValidate;

public class ConsoleLottoNumbersInputView implements LottoNumbersInputView {
    @Override
    public String inputLottoNumbers(){
        System.out.println(InputMessage.LOTTO_NUMBERS_INPUT_MESSAGE);
        String number = Console.readLine();
        try {
            InputValidate.validateIsCorrectSizeInput(number);
            InputValidate.validateIsCorrectRange(number);
            InputValidate.validateDuplicateNumber(number);
        } catch (InputException e) {
            System.out.println(e.getMessage() + " 재입력 해주세요.");
            return inputLottoNumbers();
        }
        return number;
    }
}
