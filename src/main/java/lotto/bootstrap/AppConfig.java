package lotto.bootstrap;

import lotto.application.port.inbound.CalculateProfitUseCase;
import lotto.application.port.inbound.GenerateTicketUseCase;
import lotto.application.port.inbound.LottoUseCase;
import lotto.application.port.inbound.WinningLottoUseCase;
import lotto.application.port.outbound.LottoNumberGenerator;
import lotto.application.service.*;
import lotto.infrastructure.random.RandomLottoNumberGenerator;
import lotto.interfaces.adapter.inbound.controller.LottoController;
import lotto.interfaces.adapter.inbound.input.ConsoleLottoInput;
import lotto.interfaces.adapter.inbound.input.LottoInput;
import lotto.interfaces.adapter.inbound.parse.LottoNumberParser;
import lotto.interfaces.adapter.inbound.parse.Parser;
import lotto.interfaces.adapter.inbound.reader.ConsoleRequestReader;
import lotto.interfaces.adapter.inbound.reader.RequestReader;
import lotto.interfaces.adapter.inbound.retry.RetryExecutor;
import lotto.interfaces.adapter.outbound.output.ConsoleLottoPresenter;
import lotto.interfaces.adapter.outbound.output.LottoOutput;

import java.util.List;

public class AppConfig {
    // Random
    private final LottoNumberGenerator lottoNumberGenerator = new RandomLottoNumberGenerator();

    // Factor
    private final LottoTicketsFactory lottoTicketsFactory = new LottoTicketsFactory(lottoNumberGenerator);

    // UseCase
    private final GenerateTicketUseCase generateTicketUseCase = new RandomGenerateTicketService(lottoTicketsFactory);
    private final WinningLottoUseCase winningLottoUseCase = new WinningLottoService();
    private final CalculateProfitUseCase calculateProfitUseCase = new CalculateProfitService();
    private final LottoUseCase lottoUseCase = new LottoService(generateTicketUseCase, winningLottoUseCase, calculateProfitUseCase);

    // Input
    private final RequestReader reader = new ConsoleRequestReader();
    private final Parser<List<Integer>> lottoNumberParser = new LottoNumberParser();
    private final LottoInput lottoInput = new ConsoleLottoInput(reader, lottoNumberParser);

    // Retry
    private final RetryExecutor retryExecutor = new RetryExecutor();

    // Output
    private final LottoOutput lottoOutput = new ConsoleLottoPresenter();

    // Controller
    public LottoController controller() {
        return new LottoController(lottoUseCase, lottoInput, lottoOutput, retryExecutor);
    }


}
