package lotto.view.output;

import lotto.domain.LottosStatistic;
import lotto.domain.Money;
import lotto.domain.PurchasedLottos;

public interface OutputView {

    void printPurchasedLottos(PurchasedLottos lottos);

    void printErrorMessage(String message);

    void printStatistics(LottosStatistic statistic, Money spentMoney);
}
