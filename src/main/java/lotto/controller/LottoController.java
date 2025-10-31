package lotto.controller;
import lotto.model.*;
import lotto.view.*;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoCount lottoCount = new LottoCount();

    public void run() {
        int amount = inputView.inputAmount();
        int count = lottoCount.calculateLottoCount(amount);
        outputView.printLottoCount(count);

        // 구매한 복권 수 출력
        // 복권 번호 출력
        // 당첨 번호 입력
        // 보너스 번호 입력
        // 당첨 통계 출력
        // 수익률 출력
    }
}
