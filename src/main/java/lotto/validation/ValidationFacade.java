package lotto.validation;

import lotto.model.Money;

import java.util.List;

public class ValidationFacade {

    private final LottoNumberValidator lottoValidator = new LottoNumberValidator();
    private final BonusNumberValidator bonusValidator = new BonusNumberValidator();
    private final AmountValidator amountValidator = new AmountValidator();

    public List<Integer> parseAndValidateLottoNumbers(String input) {
        List<Integer> numbers = LottoInputParser.parseNumberList(input);
        return lottoValidator.validate(numbers);
    }

    public int parseAndValidateBonusNumber(String input) {
        int number = LottoInputParser.parseSingleNumber(input);
        return bonusValidator.validate(number);
    }

    public Money parseAndValidatePurchaseAmount(String input) {
        int parsed = amountValidator.validate(input);
        return Money.of(parsed);
    }
}
