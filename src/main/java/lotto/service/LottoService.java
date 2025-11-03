package lotto.service;

import java.util.List;
import java.util.stream.Stream;
import lotto.domain.Lotto;
import lotto.domain.LottoPurchaseAmount;
import lotto.domain.LottoResult;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.dto.LottoStatusDto;

public class LottoService {

    private final LottoIssuer lottoIssuer;

    public LottoService(LottoIssuer lottoIssuer) {
        this.lottoIssuer = lottoIssuer;
    }

    public List<Lotto> issueLottos(LottoPurchaseAmount purchaseAmount) {
        int count = purchaseAmount.calculateLottoCount();
        return Stream.generate(lottoIssuer::issueOne)
                .limit(count)
                .toList();
    }

    public LottoStatusDto createResult(List<Lotto> userLottos, WinningLotto winningLotto,
                                       LottoPurchaseAmount purchaseAmount) {

        LottoResult lottoResult = new LottoResult();

        for (Lotto userLotto : userLottos) {
            Rank rank = winningLotto.determineRank(userLotto);
            lottoResult.addResult(rank);
        }

        return LottoStatusDto.from(lottoResult, purchaseAmount);
    }

}