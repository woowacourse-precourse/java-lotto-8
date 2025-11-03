package lotto.service;

import java.util.List;
import lotto.controller.dto.LottosDto;
import lotto.controller.dto.StatisticsDto;
import lotto.domain.Lottos;
import lotto.domain.Money;
import lotto.domain.Statistics;
import lotto.domain.Wallet;
import lotto.domain.WinningLotto;
import lotto.domain.WinningStatisticsCalculator;
import lotto.domain.repository.LottoRepository;
import lotto.domain.repository.WalletRepository;

public class LottoService {

    private final LottoRepository lottoRepository;
    private final WalletRepository walletRepository;
    private final LottoMachine lottoMachine;
    private final WinningStatisticsCalculator winningStatisticsCalculator;

    public LottoService(LottoRepository lottoRepository, WalletRepository walletRepository, LottoMachine lottoMachine,
                        WinningStatisticsCalculator winningStatisticsCalculator) {
        this.lottoRepository = lottoRepository;
        this.walletRepository = walletRepository;
        this.lottoMachine = lottoMachine;
        this.winningStatisticsCalculator = winningStatisticsCalculator;
    }

    public void saveMoney(long amount) {
        Money money = new Money(amount);
        Wallet wallet = new Wallet(money);
        walletRepository.save(wallet);
    }

    public LottosDto buyLottos() {
        Wallet wallet = walletRepository.find();
        int purchaseCount = wallet.getPurchaseCount();

        Lottos lottos = lottoMachine.issueLottos(purchaseCount);

        wallet.spend(purchaseCount);
        walletRepository.save(wallet);
        lottoRepository.save(lottos);

        return LottosDto.from(lottos);
    }

    public StatisticsDto calculateStatistics(List<Integer> winningNumbers, int bonusNumber) {
        Lottos lottos = lottoRepository.find();
        Wallet wallet = walletRepository.find();

        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        Statistics statistics = winningStatisticsCalculator.calculate(lottos, winningLotto, wallet);

        return StatisticsDto.from(statistics);
    }
}
