package lotto;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        //구입 금액 입력
        int ticketCount = InputView.readPurchaseAmount();

        //로또 리스트 생성
        List<Lotto> lottos = Lotto.createRandomLottos(ticketCount);
        OutputView.viewRandomLottos(ticketCount, lottos);

        //당첨 번호 입력
        Lotto winningLotto = InputView.readWinningLotto();
        //보너스 번호 입력
        Integer bonusLotto = InputView.readBonusLotto(winningLotto);

        //당첨 통계
        List<Integer> winningStatistics = Lotto.calculateWinningStatistics(lottos,winningLotto,bonusLotto);
        OutputView.viewWinningStatistics(ticketCount, winningStatistics);
    }

}
