package lotto.dto.request;

import static lotto.util.InputValidator.validateIndividualElements;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.constant.ErrorMessage;

public record RegisterWinningLottoNumberDto(
    List<Integer> numbers,
    Integer bonusNumber
) {
    private static final String DELIMITER = ",";

    public static RegisterWinningLottoNumberDto of(String winningNumbers, String bonusNumber) {
        String[] splitWinningNumbers = winningNumbers.split(DELIMITER);
        validateIndividualElements(splitWinningNumbers);

        List<Integer> parseNumbers = parseNumbers(splitWinningNumbers);
        Integer parseBonusNumber = parseNumber(bonusNumber);
        return new RegisterWinningLottoNumberDto(parseNumbers, parseBonusNumber);
    }

    private static List<Integer> parseNumbers(String[] numbers) {
        return Arrays.stream(numbers)
            .map(String::strip)
            .map(RegisterWinningLottoNumberDto::parseNumber)
            .collect(Collectors.toList());
    }

    private static Integer parseNumber(String number) {
        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_FORMAT);
        }
    }
}
