package lotto.service;

import lotto.constants.LottoConstants;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.Statistics;
import lotto.domain.WinningLotto;
import lotto.dto.LottoDTO;
import lotto.dto.PurchasedLottosDTO;
import lotto.dto.StatisticsDTO;
import lotto.util.Validator;

import java.util.List;

public class LottoService {
    private final LottoMachine lottoMachine;

    public LottoService() {
        this.lottoMachine = new LottoMachine();
    }

    public PurchasedLottosDTO purchaseLottos(String purchaseAmountInput) {
        int amount = Validator.validatePurchageAmount(purchaseAmountInput);
        List<Lotto> lottos = lottoMachine.purchaseLottos(amount);

        return convertToPurchasedLottosDTO(lottos);
    }

    public PurchasedLottosDTO convertToPurchasedLottosDTO(List<Lotto> lottos) {
        List<LottoDTO> dtoList = lottos.stream()
                .map(lotto -> new LottoDTO(lotto.getSortedNumbers()))
                .toList();
        return new PurchasedLottosDTO(dtoList);
    }

    public StatisticsDTO calculateStatistics(PurchasedLottosDTO purchasedLottosDTO,
                                             String winningNumbersInput,
                                             String bonusNumberInput) {
        List<Lotto> userLottos = convertToDomainLottos(purchasedLottosDTO);
        WinningLotto winningLotto = creatWinningLotto(winningNumbersInput, bonusNumberInput);

        Statistics statistics = new Statistics(userLottos, winningLotto);

        int purchaseAmount = userLottos.size() * LottoConstants.LOTTO_PRICE;
        double roi = statistics.calculateROI(purchaseAmount);

        return new StatisticsDTO(statistics.getResults(), roi);
    }

    private List<Lotto> convertToDomainLottos(PurchasedLottosDTO dto) {
        return dto.lottos().stream()
                .map(lottoDTO -> new Lotto(lottoDTO.numbers()))
                .toList();
    }

    private WinningLotto creatWinningLotto(String winningNumbersInput, String bonusNumberInput) {
        Lotto winningNumbers = new Lotto(Validator.validateWinningNumbers(winningNumbersInput));
        int bonusNumber = Validator.validateBonusNumber(bonusNumberInput);

        return new WinningLotto(winningNumbers, bonusNumber);
    }
}
