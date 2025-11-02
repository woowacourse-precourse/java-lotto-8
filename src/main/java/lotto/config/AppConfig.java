package lotto.config;

import lotto.service.LottoIssueService;
import lotto.service.LottoIssueServiceImpl;
import lotto.service.LottoMatchService;
import lotto.service.LottoMatchServiceImpl;
import lotto.service.LottoStatisticsService;
import lotto.service.LottoStatisticsServiceImpl;
import lotto.view.InputView;
import lotto.view.OutputView;

public class AppConfig {
    private static AppConfig instance;

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoIssueService lottoIssueService;
    private final LottoMatchService lottoMatchService;
    private final LottoStatisticsService lottoStatisticsService;

    private AppConfig() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoIssueService = new LottoIssueServiceImpl();
        this.lottoMatchService = new LottoMatchServiceImpl();
        this.lottoStatisticsService = new LottoStatisticsServiceImpl();
    }

    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public InputView getInputView() {
        return inputView;
    }

    public OutputView getOutputView() {
        return outputView;
    }

    public LottoIssueService getLottoIssueService() {
        return lottoIssueService;
    }

    public LottoMatchService getLottoMatchService() {
        return lottoMatchService;
    }

    public LottoStatisticsService getLottoStatisticsService() {
        return lottoStatisticsService;
    }
}