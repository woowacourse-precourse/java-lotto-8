package lotto.config;

import lotto.controller.Controller;
import lotto.domain.lotto.Lottos;
import lotto.domain.lotto.WinningLotto;
import lotto.domain.money.Money;
import lotto.presentation.input.ConsoleInput;
import lotto.presentation.input.Input;
import lotto.presentation.output.ConsoleOutput;
import lotto.presentation.output.Output;
import lotto.presentation.view.ConsoleView;
import lotto.presentation.view.View;
import lotto.service.LottoFacade;
import lotto.service.calculator.Calculator;
import lotto.service.calculator.CalculatorImpl;
import lotto.service.generator.LottoGenerator;
import lotto.service.generator.LottoGeneratorImpl;
import lotto.service.generator.LottoNumberPicker;
import lotto.service.generator.RandomLottoNumberPicker;
import lotto.service.repo.LottoRepository;
import lotto.service.repo.MoneyRepository;
import lotto.service.repo.SingleLottosRepository;
import lotto.service.repo.SingleMoneyRepository;
import lotto.service.statistic.LottoStatisticGenerator;
import lotto.service.statistic.LottoStatisticGeneratorImpl;

public class AppConfig {
    private static final AppConfig INSTANCE = new AppConfig();

    private AppConfig() {
    }

    public static AppConfig getInstance() {
        return INSTANCE;
    }

    public Controller controller() {
        return new Controller(view(), lottoFacade());
    }

    private LottoFacade lottoFacade() {
        return new LottoFacade(
            lottoGenerator(),
            lottoResultGenerator(),
            calculator(),
            lottoRepository(),
            moneyRepository()
        );
    }

    private LottoStatisticGenerator lottoResultGenerator() {
        return new LottoStatisticGeneratorImpl();
    }

    private Calculator calculator() {
        return new CalculatorImpl();
    }

    private MoneyRepository<Money> moneyRepository() {
        return new SingleMoneyRepository();
    }

    private LottoRepository<Lottos, WinningLotto> lottoRepository() {
        return new SingleLottosRepository();
    }

    private LottoGenerator lottoGenerator() {
        return new LottoGeneratorImpl(lottoNumberPicker());
    }

    private LottoNumberPicker lottoNumberPicker() {
        return new RandomLottoNumberPicker();
    }

    private View view() {
        return new ConsoleView(input(), output());
    }

    private Input input() {
        return new ConsoleInput();
    }

    private Output output() {
        return new ConsoleOutput();
    }
}
