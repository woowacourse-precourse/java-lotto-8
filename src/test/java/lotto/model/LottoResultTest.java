package lotto.model;

import lotto.model.service.LottoChecker;
import lotto.model.result.LottoResult;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottoResultTest {
    @Test
    void 수익률_정상_계산(){
        // given
        Lotto lotto = new Lotto(Arrays.asList(1,2,3,4,5,6));
        Lottos lottos = new Lottos();
        lottos.addLotto(lotto);

        WinningNumber winningNumber = new WinningNumber("1,3,5,7,9,11");
        BonusNumber bonusNumber = new BonusNumber("45");
        LottoChecker lottoChecker = new LottoChecker();
        LottoResult lottoResult = new LottoResult();

        // when
        int purchasePrice = 1000;
        lottoChecker.compareBetweenLottoNumbersAndWinningNumbers(lottos, winningNumber, bonusNumber, lottoResult);

        // then
        double profitRate = 500;
        assertThat(lottoResult.getProfitRate(purchasePrice)).isEqualTo(profitRate);
    }
}