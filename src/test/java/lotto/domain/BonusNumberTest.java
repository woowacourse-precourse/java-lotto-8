package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class BonusNumberTest {

    @Nested
    class 기능_테스트 {

        @Test
        void 정상적인_보너스_번호는_예외가_발생하지_않는다() {
            assertDoesNotThrow(() -> new BonusNumber(7));
        }

        @Test
        void 보너스_번호_값을_정상적으로_반환한다() {
            BonusNumber bonusNumber = new BonusNumber(45);

            assertThat(bonusNumber.bonusNumber()).isEqualTo(45);
        }
    }

    @Nested
    class 예외_테스트 {

        @Test
        void 보너스_번호는_1부터_45_사이여야_한다() {
            assertAll(
                    () -> assertThatThrownBy(() -> new BonusNumber(0))
                            .isInstanceOf(IllegalArgumentException.class),
                    () -> assertThatThrownBy(() -> new BonusNumber(46))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }
    }
}
