package lotto.service;

import lotto.domain.LottoTickets;
import lotto.domain.WinningLotto;
import lotto.dto.GameResultDto;

public class LottoGameService {
    private static final int LOTTO_UNIT_PRICE = 1_000;

    private final LottoNumberService numberService;
    private final LottoGameLogicService logicService;

    public LottoGameService() {
        this.numberService = new LottoNumberService();
        this.logicService = new LottoGameLogicService();
    }

    public LottoGameService(LottoNumberService numberService,
                            LottoGameLogicService logicService) {
        this.numberService = numberService;
        this.logicService = logicService;
    }

    public GameResultDto runGame(int purchaseAmount, String winningNumbers, String bonusNumber) {
        LottoTickets tickets = numberService.generateRandomTickets(purchaseAmount / LOTTO_UNIT_PRICE);
        WinningLotto winningLotto = numberService.createWinningLotto(winningNumbers, bonusNumber);
        return logicService.calculateResult(tickets, winningLotto, purchaseAmount);
    }
}
