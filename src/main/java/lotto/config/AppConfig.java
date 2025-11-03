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
import lotto.domain.*;
import lotto.domain.winningPolicy.BonusMatchPolicy;
import lotto.domain.winningPolicy.MatchCountPolicy;
import lotto.domain.winningPolicy.WinningPolicy;

import java.util.List;

public class AppConfig {
    public LottoStarter lottoStarter() {
        return new LottoService(inputHandler(), outputHandler(), new LottoMachine(numberGenerator()));
    }

    public static List<WinningPolicy> winningPolicies() {
        return List.of(new BonusMatchPolicy(),
                new MatchCountPolicy(3, Prize.fifth), new MatchCountPolicy(4, Prize.forth),
                new MatchCountPolicy(5, Prize.third), new MatchCountPolicy(6, Prize.first));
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
