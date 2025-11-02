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
    void 보너스_숫자가_1부터_45까지의_숫자일_경우_예외가_발생하지_않아야_한다() {
        Assertions.assertThatCode(() -> input.validateInput(45))
                .doesNotThrowAnyException();

    }

    @ParameterizedTest
    @ValueSource(ints = {-1 , 46})
    void 보너스_숫자가_1부터_45까지의_숫자가_아닐_경우_예외가_발생해야_한다(int number) {
        Assertions.assertThatThrownBy(() -> input.validateInput(number))
                .isInstanceOf(IllegalArgumentException.class);

    }


}