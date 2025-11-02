package lotto.ui.input;

import java.util.List;
import lotto.exception.ErrorMessage;
import lotto.util.Converter;
import lotto.util.Validator;

public class BonusNumberEnsurer extends AbstractInputRetryTemplate<Integer> {

    private final Converter converter;
    private final Validator validator;

    public BonusNumberEnsurer(Converter converter, Validator validator) {
        this.converter = converter;
        this.validator = validator;
    }

    @Override
    protected Integer doExecute(String userInput, List<Integer> numbers) throws IllegalArgumentException {
        if (userInput.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_ERROR.toString());
        }

        int bonusNumber = converter.convertToInteger(userInput);

        validator.validateBonusNumber(bonusNumber, numbers);
        return bonusNumber;
    }

    @Override
    protected Integer doExecute(String userInput) throws IllegalArgumentException {
        throw new UnsupportedOperationException("이 클래스는 BonusNumberEnsurer에서는 사용되지 않습니다.");
    }
}
