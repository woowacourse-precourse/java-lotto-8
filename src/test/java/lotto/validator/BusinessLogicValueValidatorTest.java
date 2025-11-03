package lotto.validator;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import lotto.LottoGame;
import org.assertj.core.api.Assert;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BusinessLogicValueValidatorTest {

    @Test
    @DisplayName("정상입력은 예외가 발생하지 않는다.")
    void 정상_입력은_예외가_발생하지_않는다() {
        Assertions.assertThatNoException()
                .isThrownBy(() -> BusinessLogicValueValidator.validate(List.of(1, 2, 3, 4, 5, 6)));
    }

    @Test
    @DisplayName("로또 번호 범위를 벗어난 번호는 예외를 발생시켜야한다.")
    void 로또_번호_범위를_벗어난_번호는_예외를_발생시켜야한다() {
        Assertions.assertThatThrownBy(() -> BusinessLogicValueValidator.validateRangeOf(46))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("중복된 로또 번호는 예외를 발생시켜야한다.")
    void 중복된_로또_번호는_예외를_발생시켜야_한다() {
        Assertions.assertThatThrownBy(() -> BusinessLogicValueValidator.validateRepetition(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 번호의 개수가 정해진 값과 일치해야한다.")
    void 로또_번호의_개수가_정해진_값과_일치해야_한다() {
        Assertions.assertThatThrownBy(
                        () -> BusinessLogicValueValidator.validateNumOfLotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("천원단위가 아닌 구매금액은 예외가 발생해야한다.")
    void 단위가_맞지_않는_구매금액은__예외() {
        LottoGame lottoGame = new LottoGame();
        Assertions.assertThatThrownBy(() -> BusinessLogicValueValidator.validatePurchaseAmount(753))
                .isInstanceOf(IllegalArgumentException.class);
    }

}