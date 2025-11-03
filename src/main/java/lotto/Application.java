package lotto;

import lotto.controller.LottoController;
import lotto.domain.LottoGenerator;
import lotto.mapper.StatisticsMapper;
import lotto.service.LottoService;
import lotto.util.Parser;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        Parser parser = new Parser();
        OutputView outputView = new OutputView();
        LottoGenerator lottoGenerator = new LottoGenerator();
        LottoService lottoService = new LottoService(lottoGenerator);
        StatisticsMapper statisticsMapper = new StatisticsMapper();

        LottoController lottoController = new LottoController(inputView, parser, outputView, lottoService,
                statisticsMapper);

        lottoController.run();
    }
}
