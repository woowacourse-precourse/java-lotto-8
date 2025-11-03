package lotto.controller;

import java.util.List;
import lotto.domain.WinningNumbers;
import lotto.global.dto.LottosDto;
import lotto.global.dto.RankResultDto;
import lotto.global.dto.WinningNumbersDto;
import lotto.global.mapper.LottosMapper;
import lotto.global.mapper.WinningNumbersMapper;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final LottoService lottoService;
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController() {
        this.lottoService = new LottoService();
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        try {
            // 구입 금액 입력 받기 (2)
            int purchaseAmount = inputView.readPurchaseAmount();

            // 로또 장수 계산 및 발행 후 출력 (3,4)
            LottosDto lottosDto = lottoService.purchaseLottos(purchaseAmount);
            outputView.printLottos(lottosDto);

            // 로또 당첨 번호 및 보너스 번호 입력 (5)
            List<Integer> winningNumbersInput = inputView.readWinningNumbers();
            int bonusNumber = inputView.readBonusNumber();

            // DTO → 객체 변환
            WinningNumbersDto winningNumbersDto = new WinningNumbersDto(winningNumbersInput, bonusNumber);
            WinningNumbers winningNumbers = WinningNumbersMapper.toDomain(winningNumbersDto);

            // 당첨 통계 및 수익률 계산 후 출력 (6,7)
            RankResultDto resultDto = lottoService.calculateWinningStatistics(
                    LottosMapper.toDomain(lottosDto),
                    winningNumbers,
                    purchaseAmount
            );
            outputView.printStatistics(resultDto.rankResults(), resultDto.profitRate());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
