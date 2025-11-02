package lotto;

import lotto.domain.Lotto;
import lotto.domain.Rank; // Rank 임포트
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map; // Map 임포트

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
        WinningLotto winningLotto = null;
        while (winningLotto == null) {
            try {
                int bonusNumber = inputView.readBonusNumber();
                winningLotto = new WinningLotto(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        // --- 5단계 추가 ---
        // 6. 당첨 통계 계산
        Map<Rank, Integer> statistics = lottoService.calculateStatistics(lottos, winningLotto);

        // 7. 수익률 계산
        double profitRate = lottoService.calculateProfitRate(statistics, purchaseAmount);

        // 8. 결과 출력
        outputView.printStatistics(statistics);
        outputView.printProfitRate(profitRate);
        // --- 5단계 추가 끝 ---
    }
}