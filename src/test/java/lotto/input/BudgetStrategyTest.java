package lotto.input;

import lotto.common.ErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class BudgetStrategyTest {

    private BudgetStrategy budgetStrategy;

    @BeforeEach
    void setUp() {
        budgetStrategy = new BudgetStrategy();
    }

    @Test
    void 사용자입력을_숫자로변환() {
        String input = "1000";
        Integer result = budgetStrategy.parseInput(input);
        assertThat(result).isEqualTo(1000);
    }

    @Test
    void 사용자입력이_숫자형식이_아닐경우_예외() {
        String input = "1000d";
        assertThatThrownBy(()->budgetStrategy.parseInput(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_BUDGET_FORMAT.getMessage());
    }

    @Test
    void 로또구입금액이_0일경우_예외() {
        Integer budget = 0;
        assertThatThrownBy(()->budgetStrategy.validate(budget))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.BUDGET_POSITIVE.getMessage());
    }

    @Test
    void 로또구입금액이_음수일경우_예외() {
        Integer budget = -1000;
        assertThatThrownBy(()->budgetStrategy.validate(budget))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.BUDGET_POSITIVE.getMessage());
    }

    @Test
    void 로또구입금액이_1000으로_나누어_떨어지지_않을경우_예외() {
        Integer budget = 1001;
        assertThatThrownBy(()->budgetStrategy.validate(budget))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.BUDGET_UNIT.getMessage());
    }
}