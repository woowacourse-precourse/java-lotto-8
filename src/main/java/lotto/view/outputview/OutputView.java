package lotto.view.outputview;

import lotto.lotto.model.Lotto;
import lotto.lotto.model.Result;

import java.util.List;

public interface OutputView {
    public void printLottosList(List<Lotto> lottos);
    public void printLastResult(Result result, int inputCost);
    public double calculateReturnRate(Result result, int inputCost);
}
