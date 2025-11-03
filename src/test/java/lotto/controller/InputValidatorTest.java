package lotto.controller;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class InputValidatorTest {

    InputValidator inputValidator = new InputValidator();

    @Test
    void validatePurchaseAmount() {
        assertThat(inputValidator.validatePurchaseAmount(15000)).isEqualTo(true);
    }

    @Test
    void validatePurChaseAmountFail() {
        assertThatThrownBy(() -> inputValidator.validatePurchaseAmount(1500))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void validateRange() {

        assertThatThrownBy(() -> inputValidator.validateRange(46))
                .isInstanceOf(IllegalArgumentException.class);
    }
}