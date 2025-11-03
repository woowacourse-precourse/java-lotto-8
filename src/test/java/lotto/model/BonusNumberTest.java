package lotto.model;

import lotto.model.exception.ModelErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class BonusNumberTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    @DisplayName("보너스 번호가 " + LottoFeature.MIN_NUMBER + "보다 크고" + LottoFeature.MAX_NUMBER + "작지 않으면 예외가 발생한다")
    void fail_lottoNumbersOutOfRangeTest(int number) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> BonusNumber.of(number))
                .withMessage(ModelErrorMessage.OUT_OF_LOTTO_NUMBER_RANGE.getMessage());
    }
}