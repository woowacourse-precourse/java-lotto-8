package lotto.controller;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.view.input.InputView;
import lotto.view.output.OutputView;

public class LottoController {
    private final InputView input = new InputView();
    private final OutputView output = new OutputView();
    private final LottoGenerator lottoGenerator = new LottoGenerator();

    public void run(){
        Integer purchase = readPurchaseAmount();

        List<Lotto> purchasedLotto = lottoGenerator.generateLotto(purchase);
        Lottos purchasedLottos = new Lottos(purchasedLotto, purchase);

        output.printPurchaseCount(purchasedLotto.size());
        output.printLotto(purchasedLotto);

        Lotto winningLotto = readWinningLotto();
        int bonusNumber = readBonusNumber(winningLotto);

        Map<LottoResult, Integer> results = purchasedLottos.calculateResults(winningLotto, bonusNumber);
        long totalPrize = purchasedLottos.calculateTotalPrize(results);
        double roi = purchasedLottos.calculateROI(totalPrize);

        output.printWinningStatistics(results);
        output.printROI(roi);
    }

    private Integer readPurchaseAmount(){
        while(true){
            try{
                return input.readInputPurchase();
            } catch (IllegalArgumentException e){
                output.printErrorMessage(e.getMessage());
            }
        }
    }

    private Lotto readWinningLotto(){
        while(true){
            try{
                return input.readInputLotto();
            } catch (IllegalArgumentException e){
                output.printErrorMessage(e.getMessage());
            }
        }
    }

    private int readBonusNumber(Lotto lotto){
        while(true){
            try{
                return input.readInputBonus(lotto);
            } catch (IllegalArgumentException e){
                output.printErrorMessage(e.getMessage());
            }
        }
    }
}
