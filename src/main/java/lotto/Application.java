package lotto;

import lotto.domain.Lotto;
import lotto.domain.WinningLotto; // WinningLotto 임포트
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // 객체 생성 (의존성 주입)
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoService lottoService = new LottoService();

        // 1. 로또 구입 금액 입력
        int purchaseAmount = inputView.readPurchaseAmount();

        // 2. 로또 발행
        List<Lotto> lottos = lottoService.issueLottos(purchaseAmount);
        int lottoCount = lottoService.calculateLottoCount(purchaseAmount);

        // 3. 발행된 로또 출력
        outputView.printPurchaseCount(lottoCount);
        outputView.printLottos(lottos);

        // 4. 당첨 번호 입력
        Lotto winningNumbers = inputView.readWinningNumbers();

        // 5. 보너스 번호 입력
        // WinningLotto 생성을 Application에서 하지 않고, Service(혹은 Controller)에서 하도록
        // 캡슐화하는 것이 더 좋은 설계일 수 있으나, 우선은 흐름대로 진행합니다.
        WinningLotto winningLotto = null;
        while (winningLotto == null) {
            try {
                int bonusNumber = inputView.readBonusNumber();
                winningLotto = new WinningLotto(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        // TODO: 당첨 통계 계산 및 출력 흐름 추가 필요
    }
}