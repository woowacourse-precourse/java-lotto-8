package lotto.service;

import static lotto.domain.Lotto.MAX_NUMBER;
import static lotto.domain.Lotto.MIN_NUMBER;
import static lotto.domain.Lotto.SIZE;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.WinningNumbers;
import lotto.domain.validator.PurchaseAmountValidator;
import lotto.global.dto.LottosDto;
import lotto.global.dto.RankResultDto;
import lotto.global.mapper.LottosMapper;
import lotto.global.mapper.RankResultMapper;
import lotto.global.util.RandomGenerator;

public class LottoService {

    // 구입 금액을 입력받아 로또 묶음(Lottos) 발행
    public LottosDto purchaseLottos(int purchaseAmount) {
        PurchaseAmountValidator.validate(purchaseAmount);

        int lottoAmount = purchaseAmount / Lotto.PRICE;
        List<Lotto> lottos = generateLottos(lottoAmount);
        Lottos domainLottos = new Lottos(lottos);

        return LottosMapper.toDto(domainLottos);
    }

    // 당첨 통계 및 수익률 분석
    public RankResultDto calculateWinningStatistics(Lottos lottos, WinningNumbers winningNumbers, int purchaseAmount) {
        var resultMap = lottos.calculateWinningStatistics(winningNumbers);
        LottoResult result = new LottoResult(resultMap, purchaseAmount);

        return RankResultMapper.toDto(result);
    }

    private List<Lotto> generateLottos(int amount) {
        List<Lotto> result = new ArrayList<>();

        for (int i = 0; i < amount; i++) {
            result.add(generateLotto());
        }
        return result;
    }

    private Lotto generateLotto() {
        List<Integer> numbers = RandomGenerator.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, SIZE);
        return new Lotto(numbers);
    }
}
