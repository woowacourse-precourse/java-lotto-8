package lotto.service;

import lotto.LottoConstants;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.dto.LottoResult;
import org.assertj.core.api.Assertions;
import org.assertj.core.data.Offset;
import org.junit.jupiter.api.Test;

import java.util.List;

public class LottoCalculateServiceTest {
    private final LottoCalculateService lottoCalculateService = new LottoCalculateService();
    
    @Test
    void 알맞은_수익률을_반환해야_한다() {
        List<Lotto> lottos = List.of(new Lotto(List.of(1,2,3,4,5,6)), new Lotto(List.of(6,5,4,3,2,1)));
        WinningLotto winningLotto = new WinningLotto(List.of(1,2,3,4,5,6));
        BonusNumber bonusNumber = new BonusNumber(7, winningLotto);
        LottoResult result = lottoCalculateService.summingLottoResult(lottos, winningLotto, bonusNumber);

        long usedMoney = (long) LottoConstants.LOTTO_PRICE * lottos.size();
        //부동 소수점 비교 (0.0001 오차는 무시)
        Assertions.assertThat(result.profitRate()).isCloseTo(
                (((double)Rank.FIRST.getPrize() * 2)/ usedMoney) * 100.0, Offset.offset(0.0001)
        );
    }

    @Test
    void 로또_일치_개수에_따라_당첨된_순위들을_반환한다() {
        List<Lotto> lottos = List.of(new Lotto(List.of(1,2,3,4,5,45)), new Lotto(List.of(6,5,4,3,2,1)), new Lotto(List.of(7,8,9,10,11,12)));
        WinningLotto winningLotto = new WinningLotto(List.of(1,2,3,4,5,6));
        BonusNumber bonusNumber = new BonusNumber(45, winningLotto);
        LottoResult result = lottoCalculateService.summingLottoResult(lottos, winningLotto, bonusNumber);

        Assertions.assertThat(result.earnedRanks())
                .containsOnly(
                        Assertions.entry(Rank.FIRST, 1),
                        Assertions.entry(Rank.SECOND, 1)
                );
    }
}
