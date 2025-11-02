package lotto.ui.input;

import java.util.ArrayList;
import java.util.List;
import lotto.exception.ErrorMessage;
import lotto.util.Converter;
import lotto.util.Validator;

public class WinningNumberEnsurer extends AbstractInputRetryTemplate<List<Integer>> {

    private final Converter converter;
    private final Validator validator;

    public WinningNumberEnsurer(Converter converter, Validator validator) {
        this.converter = converter;
        this.validator = validator;
    }

    @Override
    protected List<Integer> doExecute(String userInput) throws IllegalArgumentException {
        List<Integer> winningNumber = new ArrayList<>();

        if (userInput.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_ERROR.toString());
        }

        String[] split = userInput.split(",");
        for (String s : split) {
            int convertedInputElement = converter.convertToInteger(s.trim());
            winningNumber.add(convertedInputElement);
        }

        validator.validateWinningNumber(winningNumber);
        return winningNumber;
    }

    @Override
    protected List<Integer> doExecute(String userInput, List<Integer> numbers) throws IllegalArgumentException {
        throw new UnsupportedOperationException("해당 메서드는 BonusNumberEnsurer 에서만 사용합니다.");
    }
}
