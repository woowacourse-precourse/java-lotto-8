package lotto.bootstrap;

import lotto.application.port.inbound.LottoUseCase;
import lotto.application.port.outbound.LottoNumberGenerator;
import lotto.application.service.LottoPorts;
import lotto.application.port.outbound.Provider;
import lotto.application.service.*;
import lotto.domain.common.PurchaseMoney;
import lotto.domain.lotto.LottoTickets;
import lotto.domain.lotto.WinningLotto;
import lotto.infrastructure.provider.LottoTicketsProvider;
import lotto.infrastructure.provider.PurchaseMoneyProvider;
import lotto.infrastructure.provider.WinningLottoProvider;
import lotto.infrastructure.random.RandomLottoNumberGenerator;
import lotto.interfaces.adapter.inbound.controller.LottoController;
import lotto.interfaces.adapter.inbound.input.ConsoleLottoInput;
import lotto.interfaces.adapter.inbound.parse.LottoNumberParser;
import lotto.interfaces.adapter.inbound.parse.Parser;
import lotto.interfaces.adapter.inbound.reader.ConsoleRequestReader;
import lotto.interfaces.adapter.inbound.reader.RequestReader;
import lotto.interfaces.adapter.inbound.retry.RetryExecutor;
import lotto.interfaces.adapter.outbound.output.ConsoleLottoPresenter;
import lotto.interfaces.adapter.outbound.output.LottoOutput;

import java.util.List;

public class AppConfig {
    // Provider
    private final Provider<PurchaseMoney> purchaseMoneyProvider = new PurchaseMoneyProvider();
    private final Provider<LottoTickets> lottoTicketsProvider = new LottoTicketsProvider();
    private final Provider<WinningLotto> winningLottoProvider = new WinningLottoProvider();

    // Random
    private final LottoNumberGenerator lottoNumberGenerator = new RandomLottoNumberGenerator();

    // Factor
    private final LottoTicketsFactory lottoTicketsFactory = new LottoTicketsFactory(lottoNumberGenerator);

    // Service
    private final LottoPorts lottoPorts = new LottoPorts(purchaseMoneyProvider, lottoTicketsProvider, winningLottoProvider);

    // UseCase
    private final LottoUseCase lottoUseCase = new LottoService(lottoPorts, lottoTicketsFactory);

    // Input
    private final RequestReader reader = new ConsoleRequestReader();
    private final Parser<List<Integer>> lottoNumberParser = new LottoNumberParser();
    private final ConsoleLottoInput consoleLottoInput = new ConsoleLottoInput(reader, lottoNumberParser);

    // Output
    private final LottoOutput lottoOutput = new ConsoleLottoPresenter();

    // Controller
    public LottoController controller() {
        return new LottoController(lottoUseCase, consoleLottoInput, lottoOutput, new RetryExecutor());
    }


}
