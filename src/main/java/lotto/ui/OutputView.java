package lotto.ui;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.global.constant.message.LottoMessage;

public class OutputView {

    public OutputView() {
    }

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printPurchaseQuantity(int quantity) {
        System.out.printf(LottoMessage.LOTTO_COUNT_FORMAT.getText(), quantity);
    }

    public void printPurchaseLottos(List<Lotto> Lottos) {
        Lottos.forEach((lotto) -> {
            System.out.println(lotto.toString());
        });
    }

    public void printDrawResults(Map<Rank, Long> lottoResults) {
        System.out.println(LottoMessage.RESULT_HEADER.getText());

        lottoResults.forEach((rank, rankCount) -> {
            System.out.printf(rank.getWinningMassage(), rankCount);
        });
    }

    public void printLottoRateOfReturn(double LottoRateOfReturn) {
        System.out.printf(LottoMessage.PROFIT_RATE_FORMAT.getText(), LottoRateOfReturn);
    }
}
