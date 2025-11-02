package lotto.config;

import lotto.adapter.in.ConsoleInputHandler;
import lotto.adapter.in.RandomNumberGenerator;
import lotto.adapter.out.ConsoleOutputHandler;
import lotto.application.LottoMachine;
import lotto.application.LottoService;
import lotto.application.provided.LottoStarter;
import lotto.application.required.InputHandler;
import lotto.application.required.NumberGenerator;
import lotto.application.required.OutputHandler;

public class AppConfig {
    public LottoStarter lottoStarter() {
        return new LottoService(inputHandler(), outputHandler(), new LottoMachine(numberGenerator()));
    }

    private InputHandler inputHandler() {
        return new ConsoleInputHandler();
    }

    private OutputHandler outputHandler() {
        return new ConsoleOutputHandler();
    }

    private NumberGenerator numberGenerator() {
        return new RandomNumberGenerator();
    }
}
