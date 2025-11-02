package lotto;

import lotto.controller.LottoController;
import lotto.service.issuer.LottoAutomaticIssuer;
import lotto.service.issuer.LottoIssuer;
import lotto.service.issuer.LottoNumberGenerator;
import lotto.service.resultcalculator.LottoResultCalculator;
import lotto.service.resultcalculator.LottoResultCalculatorImpl;
import lotto.ui.input.BonusNumberEnsurer;
import lotto.ui.input.InputHandler;
import lotto.ui.input.MoneyEnsurer;
import lotto.ui.input.WinningNumberEnsurer;
import lotto.ui.output.OutputHandler;
import lotto.ui.output.ResultFormatter;
import lotto.util.Converter;
import lotto.util.Validator;

public class ClassGenerator {

    public static LottoController readyAllInstance() {
        InputHandler inputHandler = prepareInputHandler();
        OutputHandler outputHandler = prepareOutputHandler();

        LottoIssuer lottoIssuer = prepareLottoIssuer();
        LottoResultCalculator resultCalculator = new LottoResultCalculatorImpl();

        return new LottoController(inputHandler, outputHandler, lottoIssuer, resultCalculator);
    }

    private static LottoIssuer prepareLottoIssuer() {
        LottoNumberGenerator generator = new LottoNumberGenerator();
        return new LottoAutomaticIssuer(generator);
    }

    private static OutputHandler prepareOutputHandler() {
        ResultFormatter resultFormatter = new ResultFormatter();
        return new OutputHandler(resultFormatter);
    }

    private static InputHandler prepareInputHandler() {
        Converter converter = new Converter();
        Validator validator = new Validator();

        BonusNumberEnsurer bonusNumberEnsurer = new BonusNumberEnsurer(converter, validator);
        MoneyEnsurer moneyEnsurer = new MoneyEnsurer(converter, validator);
        WinningNumberEnsurer winningNumberEnsurer = new WinningNumberEnsurer(converter, validator);

        return new InputHandler(moneyEnsurer, winningNumberEnsurer, bonusNumberEnsurer);
    }
}
