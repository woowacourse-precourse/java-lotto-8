package lotto.ui.input;

import java.util.List;
import lotto.exception.ErrorMessage;
import lotto.util.Converter;
import lotto.util.Validator;

public class MoneyEnsurer extends AbstractInputRetryTemplate<Integer> {

    private final Converter converter;
    private final Validator validator;

    public MoneyEnsurer(Converter converter, Validator validator) {
        this.converter = converter;
        this.validator = validator;
    }

    @Override
    protected Integer doExecute(String userInput) throws IllegalArgumentException {
        if (userInput.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_ERROR.toString());
        }

        int buyingAmount = converter.convertToInteger(userInput);

        validator.validateBuyingAmount(buyingAmount);

        return buyingAmount;
    }

    @Override
    protected Integer doExecute(String userInput, List<Integer> numbers) throws IllegalArgumentException {
        throw new UnsupportedOperationException("해당 메서드는 BonusNumberEnsurer 에서만 사용합니다.");
    }
}
