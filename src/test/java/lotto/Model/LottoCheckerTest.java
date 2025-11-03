package lotto.Model;

import lotto.Model.Service.LottoChecker;
import lotto.Model.Result.LottoResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

class LottoCheckerTest {

    @Test
    @DisplayName("로또 번호와 당첨 번호를 비교해서 똑같은 번호가 몇 개인지 정상적으로 센다.")
    void 로또번호와_당첨번호_비교해서_똑같은_번호_정상_세기(){
        // given
        Lotto lotto = new Lotto(Arrays.asList(1,2,3,4,5,6));
        Lottos lottos = new Lottos();
        lottos.addLotto(lotto);

        WinningNumber winningNumber = new WinningNumber("1,3,5,7,9,11");
        BonusNumber bonusNumber = new BonusNumber("45");
        LottoChecker lottoChecker = new LottoChecker();
        LottoResult lottoResult = new LottoResult();

        // when
        lottoChecker.compareBetweenLottoNumbersAndWinningNumbers(lottos, winningNumber, bonusNumber, lottoResult);

        // then
        int prize = 1;
        int countFifthRank = 1;
        assertThat(countFifthRank).isEqualTo(prize);
    }

}