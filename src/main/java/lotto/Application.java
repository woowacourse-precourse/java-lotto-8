package lotto;

import lotto.controller.LottoController;
import lotto.io.processor.LottoInputProcessor;
import lotto.io.processor.LottoOutputProcessor;
import lotto.io.validator.LottoInputValidator;
import lotto.lottogenerator.LottoNumbersGenerator;
import lotto.lottogenerator.randomnumbergenerator.MissionUtilsRandomNumberGenerator;
import lotto.service.LottoService;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        LottoController lottoController = new LottoController(
                new LottoService(new LottoNumbersGenerator(new MissionUtilsRandomNumberGenerator())),
                new LottoInputProcessor(new LottoInputValidator()),
                new LottoOutputProcessor()
        );
        lottoController.execute();
    }
}
