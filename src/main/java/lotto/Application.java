package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoIssueService;
import lotto.service.LottoMatchService;

public class Application {
    public static void main(String[] args) {
        LottoIssueService lottoIssueService = new LottoIssueService();
        LottoMatchService lottoMatchService = new LottoMatchService();

        LottoController lottoController = new LottoController(lottoIssueService, lottoMatchService);
        lottoController.run();
    }
}
