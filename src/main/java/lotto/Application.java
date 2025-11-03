package lotto;

import lotto.controller.LottoController;
import lotto.generator.NumberGenerator;
import lotto.generator.RandomNumberGenerator;
import lotto.service.JudgeService;
import lotto.service.ProfitService;
import lotto.service.PurchaseService;
import lotto.view.InputHandler;
import lotto.view.OutputHandler;

public class Application {
    public static void main(String[] args) {

        InputHandler inputHandler = new InputHandler();
        NumberGenerator generator = new RandomNumberGenerator();
        PurchaseService purchaseService = new PurchaseService(generator);
        JudgeService judgeService = new JudgeService();
        ProfitService profitService = new ProfitService();
        OutputHandler outputHandler = new OutputHandler();

        LottoController controller = new LottoController(
                inputHandler,
                purchaseService,
                judgeService,
                profitService,
                outputHandler
        );

        controller.run();
    }
}
