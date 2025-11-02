package lotto.view.input;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class BonusNumberInputTest {

    private BonusNumberInput input;


    @BeforeEach
    void init() {
        input = new BonusNumberInput();
    }
    @Test
    void test() {
        Assertions.assertThatCode(() -> input.validateInput(45))
                .doesNotThrowAnyException();

    }

    @ParameterizedTest
    @ValueSource(ints = {-1 , 46})
    void test2(int number) {
        Assertions.assertThatThrownBy(() -> input.validateInput(number))
                .isInstanceOf(IllegalArgumentException.class);

    }


}