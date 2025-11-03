package lotto.controller;

import java.util.List;
import lotto.model.Amount;
import lotto.model.Lotto;
import lotto.model.LottoRank;
import lotto.model.LottoMachine;
import lotto.model.LottoResult;
import lotto.view.Input;
import lotto.view.Output;

/**
 * 로또 애플리케이션의 메인 컨트롤러입니다.
 * <p>
 * {@link Input}을 통해 사용자 입력을 받고, {@link LottoMachine}을 통해 핵심 로직을 수행하며,
 * {@link Output}을 통해 결과를 출력하는 전체 흐름을 담당합니다.
 */
public class LottoController {
    private final Input input = new Input();
    private final Output output = new Output();

    /**
     * 로또 구입부터 당첨 통계 출력까지의 애플리케이션 전체 과정을 실행합니다.
     * <p>
     * 이 메서드는
     * 1. 구입 금액 입력
     * 2. 로또 발행 및 발행된 로또 목록 출력
     * 3. 당첨 번호 및 보너스 번호 입력
     * 4. 당첨 통계 계산 및 최종 결과 출력
     * 의 순서로 동작합니다.
     */
    public void run() {

        Amount purchaseAmount = input.readPurchaseAmount();

        int numberOfLottos = purchaseAmount.getTicketCount();

        LottoMachine lottoMachine = new LottoMachine();
        List<Lotto> lottos = lottoMachine.generateLotto(numberOfLottos);
        output.printGeneratedLotto(lottos);

        Lotto winningLotto = input.readWinningNumber();
        int bonusNumber = input.readBonusNumber();

        List<LottoRank> ranks = lottoMachine.determineRank(lottos, winningLotto, bonusNumber);
        LottoResult lottoResult = new LottoResult(ranks, purchaseAmount);
        output.printLottoResult(lottoResult);
    }
}
