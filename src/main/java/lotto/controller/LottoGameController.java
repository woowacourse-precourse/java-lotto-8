package lotto.controller;

import lotto.dto.LottoDTO;
import lotto.dto.PurchasedLottosDTO;
import lotto.dto.StatisticsDTO;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoGameController {
    private final InputView inputView;
    private final LottoService lottoService;

    public LottoGameController() {
        this.inputView = new InputView();
        this.lottoService = new LottoService();
    }

    public void run() {
        // 구매 금액 입력 후 로또 목록 DTO 반환
        String purchaseAmountInput = inputView.getPurchaseAmount();
        PurchasedLottosDTO lottosDTO = lottoService.purchaseLottos(purchaseAmountInput);

        // 구매 결과 출력
        OutputView.printPurchasedLottos(lottosDTO);

        // 당첨 번호 입력 후 당첨금 통계 DTO 반환
        String winningNumbersInput = inputView.getWinningNumbers();
        StatisticsDTO statisticsDTO = createStatistics(lottosDTO, winningNumbersInput);

        // 당첨 통계 출력
        OutputView.printStatistics(statisticsDTO);
    }

    // 보너스 숫자 입력 및 당첨금 통계 DTO 생성
    private StatisticsDTO createStatistics(PurchasedLottosDTO lottoDTO, String winningNumbersInput) {
        while (true) {
            try {
                String bonusNumberInput = inputView.getBonusNumber();
                return lottoService.calculateStatistics(lottoDTO, winningNumbersInput, bonusNumberInput);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
