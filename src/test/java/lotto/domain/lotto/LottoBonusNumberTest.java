package lotto.domain.lotto;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class LottoBonusNumberTest {

    @DisplayName("로또 번호에 보너스 숫자와 일치하는 숫자가 있으면 ture를 반환한다.")
    @Test
    void 로또_번호에_보너스_숫자와_일치하는_숫자가_있으면_ture를_반환한다(){

        LottoBonusNumber bonusNumber = new LottoBonusNumber(5);
        Set<Integer> lottoNumbers = Set.of(1, 2, 3, 4, 5, 6);

        Assertions.assertThat(bonusNumber.matchBonusNumberCheck(lottoNumbers))
                .isTrue();
    }

}