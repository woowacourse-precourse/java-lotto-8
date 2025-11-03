package lotto.service;

import java.math.BigDecimal;
import lotto.domain.lotto.Lottos;
import lotto.domain.lotto.WinningLotto;
import lotto.domain.money.Money;
import lotto.dto.request.PurchaseMoneyDto;
import lotto.dto.request.RegisterWinningLottoNumberDto;
import lotto.dto.response.LottoResultDto;
import lotto.dto.response.LottoStatisticDto;
import lotto.dto.response.PurchaseResultResponseDto;
import lotto.dto.response.RateOfReturnDto;
import lotto.service.calculator.Calculator;
import lotto.service.generator.LottoGenerator;
import lotto.service.repo.LottoRepository;
import lotto.service.repo.MoneyRepository;
import lotto.service.statistic.LottoStatisticGenerator;

public class LottoFacade {
    private final LottoGenerator lottoGenerator;
    private final LottoStatisticGenerator lottoStatisticGeneratorImpl;
    private final Calculator calculator;
    private final LottoRepository<Lottos, WinningLotto> lottoRepository;
    private final MoneyRepository<Money> moneyMoneyRepository;

    public LottoFacade(LottoGenerator lottoGenerator, LottoStatisticGenerator lottoStatisticGeneratorImpl,
                       Calculator calculator, LottoRepository<Lottos, WinningLotto> lottoRepository,
                       MoneyRepository<Money> moneyMoneyRepository) {
        this.lottoGenerator = lottoGenerator;
        this.lottoStatisticGeneratorImpl = lottoStatisticGeneratorImpl;
        this.calculator = calculator;
        this.lottoRepository = lottoRepository;
        this.moneyMoneyRepository = moneyMoneyRepository;
    }


    public PurchaseResultResponseDto purchaseLotto(PurchaseMoneyDto purchaseMoneyDto) {
        Money purchaseMoney = Money.from(purchaseMoneyDto);
        moneyMoneyRepository.save(purchaseMoney);

        Lottos lottos = lottoGenerator.createLottos(purchaseMoney);
        lottoRepository.saveLottos(lottos);
        return new PurchaseResultResponseDto(
            purchaseMoney.getNumberOfLottoCount(),
            lottos
        );
    }

    public void registerWinningLotto(RegisterWinningLottoNumberDto registerWinningLottoNumberDto) {
        WinningLotto winningLotto = WinningLotto.from(registerWinningLottoNumberDto);
        lottoRepository.saveWinningLottos(winningLotto);
    }

    public LottoResultDto getLottoResult() {
        Lottos lottos = lottoRepository.getLottos();
        WinningLotto winningLotto = lottoRepository.getWinningLotto();
        LottoStatisticDto lottoStatisticDto = lottoStatisticGeneratorImpl.createLottoStatistic(lottos, winningLotto);

        BigDecimal totalPrize = calculator.calculateTotalPrize(lottoStatisticDto);
        Money purchaseMoney = moneyMoneyRepository.getMoney();

        RateOfReturnDto rateOfReturnDto = calculator.calculateReturn(purchaseMoney, totalPrize);

        return new LottoResultDto(lottoStatisticDto, rateOfReturnDto);
    }
}
