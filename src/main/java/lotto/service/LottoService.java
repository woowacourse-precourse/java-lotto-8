package lotto.service;

import lotto.constant.LottoConstant;
import lotto.domain.Lotto;
import lotto.domain.LottoCheckHistory;
import lotto.dto.LottoWinningNumber;
import lotto.model.LottoChecker;
import lotto.model.LottoGenerator;
import lotto.model.WoowaLottoGenerator;
import lotto.model.LottoRankConverter;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class LottoService {
    private final LottoGenerator woowaLottoGenerator;

    public LottoService() {
        this(new WoowaLottoGenerator(1, 45, LottoConstant.MAX_NUMBER_COUNT));
    }

    public LottoService(LottoGenerator woowaLottoGenerator) {
        this.woowaLottoGenerator = woowaLottoGenerator;
    }

    public int getLottoCountForAmount(int amount) {
        return amount / LottoConstant.PRICE;
    }

    public Lotto generate() {
        return woowaLottoGenerator.generate();
    }

    public LottoCheckHistory check(List<Lotto> lottoList, LottoWinningNumber winningNumber) {
        LottoChecker lottoChecker = new LottoChecker(winningNumber);

        List<Integer> ranks = lottoList.stream()
                .map(lotto -> LottoRankConverter.getRank(lottoChecker.check(lotto)))
                .filter(rank -> !Objects.isNull(rank))
                .collect(Collectors.toList());

        return new LottoCheckHistory(ranks);
    }
}
