package lotto.validator;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoValidatorTest {
    LottoValidator lottoValidator = new LottoValidator();

    @Test
    void checkAmountUnits() {
        assertThat(lottoValidator.checkAmountUnits(3000)).isTrue();
        assertThatThrownBy(() -> lottoValidator.checkAmountUnits(999))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    void checkSizeOfAmount() {
        assertThat(lottoValidator.checkSizeOfAmount(3000)).isTrue();
        assertThatThrownBy(() -> lottoValidator.checkSizeOfAmount(999))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> lottoValidator.checkSizeOfAmount(10_000_000))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    @DisplayName("당첨번호의 중복을 확인한다.")
    void checkDuplication1() {
        assertThat(lottoValidator.checkDuplication(List.of(1, 2, 3, 4, 5, 6))).isTrue();
        assertThatThrownBy(() -> lottoValidator.checkDuplication(List.of(1, 1, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("보너스 번호의 중복을 확인한다.")
    void checkDuplication2() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        assertThat(lottoValidator.checkDuplication(numbers, 7)).isTrue();
        assertThatThrownBy(() -> lottoValidator.checkDuplication(numbers, 1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void checkBallNumber() {
        assertThat(lottoValidator.checkBallNumber(List.of(1, 2, 3, 4, 5, 6))).isTrue();
        assertThatThrownBy(() -> lottoValidator.checkBallNumber(List.of(1, 1, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class);
    }
}