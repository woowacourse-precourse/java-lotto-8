package lotto.view;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class LottoInputValidatorTest {

    LottoInputValidator lottoInputValidator = new LottoInputValidator();

    @Test
    void 로또값인_1000으로_나뉘지_않는_경우_예외_발생(){
        // given
        int price = 1_001;

        // when // then
        assertThatThrownBy(() -> lottoInputValidator.validateAmount(price))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호가_중복되는_경우_예외_발생(){
        // given
        Set<Integer> lottoNumbers = new HashSet<>(List.of(1, 1, 3, 4, 5, 6));

        // when // then
        assertThatThrownBy(() -> lottoInputValidator.validateMainWinningNumber(lottoNumbers))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호가_max보다_큰_경우_예외_발생(){
        // given
        Set<Integer> lottoNumbers = new HashSet<>(List.of(41, 42, 43, 44, 45, 46));

        // when // then
        assertThatThrownBy(() -> lottoInputValidator.validateMainWinningNumber(lottoNumbers))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호가_mix보다_작은_경우_예외_발생(){
        // given
        Set<Integer> lottoNumbers = new HashSet<>(List.of(0, 1, 2, 3, 4, 5));

        // when // then
        assertThatThrownBy(() -> lottoInputValidator.validateMainWinningNumber(lottoNumbers))
            .isInstanceOf(IllegalArgumentException.class);
    }

}