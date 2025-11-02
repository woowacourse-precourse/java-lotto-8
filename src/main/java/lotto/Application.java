package lotto;

import lotto.config.AppConfig;
import lotto.controller.LottoController;

public class Application {
    public static void main(String[] args) {
        AppConfig config = AppConfig.getInstance();
        
        LottoController controller = new LottoController(
                config.getInputView(),
                config.getOutputView(),
                config.getLottoIssueService(),
                config.getLottoMatchService(),
                config.getLottoStatisticsService()
        );
        
        controller.run();
    }
}