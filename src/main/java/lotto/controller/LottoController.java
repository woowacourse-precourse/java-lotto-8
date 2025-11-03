package lotto.controller;

import java.util.List;
import lotto.domain.Lottos;
import lotto.dto.LottoDTO;
import lotto.dto.StatisticsDTO;
import lotto.dto.WinningNumberDTO;
import lotto.service.LottoService;
import lotto.util.Parser;
import lotto.util.Validator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final LottoService lottoService;
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(LottoService lottoService, InputView inputView, OutputView outputView) {
        this.lottoService = lottoService;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        int purchaseMoney = getValidPurchaseMoney();
        Lottos lottos = purchaseLottos(purchaseMoney);
        showPurchasedLottos(lottos.toDto());
        WinningNumberDTO winningNumberDTO = getValidWinningNumber();
        showResults(lottos, winningNumberDTO, purchaseMoney);
    }

    private int getValidPurchaseMoney() {
        while (true) {
            try {
                String purchaseMoney = inputView.readPurchaseMoney();
                Validator.validatePurchaseMoney(purchaseMoney);
                return Parser.parseStringToInt(purchaseMoney);

            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private Lottos purchaseLottos(int purchaseMoney) {
        return lottoService.purchaseLottos(purchaseMoney);
    }

    private void showPurchasedLottos(List<LottoDTO> lottosDTO) {
        outputView.printPurchaseAmount(lottosDTO.size());
        outputView.printLottos(lottosDTO);
    }

    private WinningNumberDTO getValidWinningNumber() {
        LottoDTO lottoDTO = getWinning();
        int bonus = getBonus();
        return new WinningNumberDTO(lottoDTO.numbers(), bonus);
    }

    private LottoDTO getWinning() {
        while (true) {
            try {
                String winning = inputView.readWinning();
                Validator.validateWinning(winning);
                return new LottoDTO(Parser.parseStringToList(winning));

            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private int getBonus() {
        while (true) {
            try {
                String bonus = inputView.readBonus();
                Validator.validateBonus(bonus);
                return Parser.parseStringToInt(bonus);

            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private void showResults(Lottos lottos, WinningNumberDTO winningNumberDTO, int purchaseMoney) {
        StatisticsDTO statisticsDTO = lottoService.calculateStatistics(lottos, winningNumberDTO, purchaseMoney);
        outputView.printStatistics(statisticsDTO);
    }
}
