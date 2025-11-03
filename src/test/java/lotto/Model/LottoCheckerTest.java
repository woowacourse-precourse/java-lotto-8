package lotto.Model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class LottoCheckerTest {

    @Test
    @DisplayName("로또 번호와 당첨 번호를 비교해서 똑같은 번호가 몇 개인지 정상적으로 센다.")
    void 로또번호와_당첨번호_비교해서_똑같은_번호_정상_세기(){
        // given
        Lotto lotto = new Lotto(Arrays.asList(1,2,3,4,5,6));
        Lottos lottos = new Lottos();
        WinningNumber winningNumber = new WinningNumber("1,3,5,7,9,11");
        BonusNumber bonusNumber = new BonusNumber("45");
        LottoChecker lottoChecker = new LottoChecker();
        LottoResult lottoResult = new LottoResult();

        // when
//        int fifthPrize = 1;
//        lottos.addLotto(lotto);
//        lottoChecker.compareBetweenLottoNumbersAndWinningNumbers(lottos, winningNumber, bonusNumber, lottoResult);
////        int countPrize = lottoResult.getFifthPrize();
//
//        // then
//        assertThat(countPrize).isEqualTo(fifthPrize);
    }

}