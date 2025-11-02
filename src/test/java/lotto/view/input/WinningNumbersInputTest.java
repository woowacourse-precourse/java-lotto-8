package lotto.view.input;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class WinningNumbersInputTest {

    private WinningNumbersInput input;

    @BeforeEach
    void init() {
        input = new WinningNumbersInput();
    }


    @Test
    @DisplayName("당첨 번호가 정규식과 일치할 경우 예외가 발생하지 않아야한다")
    void 당첨_번호가_정규식과_일치할_경우_예외가_발생하지_않아야한다() {

        Assertions.assertThatCode(() -> input.validateInputPattern("1,2,3,4,5,6"))
                .doesNotThrowAnyException();

    }


    @ParameterizedTest
    @ValueSource(strings = {"1.2,3,4,5,6", " ,2,3,4,5,6", "1,2,3,4,5, ", ";,3,1,5,7,8"})
    @DisplayName("당첨 번호가 정규식과 일치하지 않을 경우 예외가 발생해야한다.")
    void 당첨_번호가_정규식과_일치하지_않을_경우_예외가_발생해야한다(String s) {
        Assertions.assertThatThrownBy(() -> input.validateInputPattern(s))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("당첨 번호를 다시 입력해주세요.");
    }




}