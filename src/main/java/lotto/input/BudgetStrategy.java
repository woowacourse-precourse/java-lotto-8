package lotto.input;

import lotto.common.ErrorMessage;
import lotto.common.Prompt;

public class BudgetStrategy implements InputStrategy<Integer>{

    private static final int LOTTO_PRICE_UNIT = 1000;

    @Override
    public String prompt() {
        return Prompt.INPUT_BUDGET.getMessage();
    }

    @Override
    public Integer parseInput(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_BUDGET_FORMAT.getMessage());
        }
    }

    @Override
    public void validate(Integer budget) {
        if (budget <= 0) {
            throw new IllegalArgumentException(ErrorMessage.BUDGET_POSITIVE.getMessage());
        }
        if(budget % LOTTO_PRICE_UNIT != 0){
            throw new IllegalArgumentException(ErrorMessage.BUDGET_UNIT.getMessage());
        }
    }
}
