package lotto.controller;

import java.util.Map;
import lotto.domain.Rank;
import lotto.view.InputView;
import lotto.view.OutputView;
import lotto.domain.LottoCalculator;
import lotto.domain.LottoGame;
import lotto.domain.LottoWallet;
import lotto.builder.LottoGameBuilder;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void playLottery(){
        int money = insertMoney();
        LottoWallet lottoWallet = buyLotto(money);
        LottoGame lottoGame = LottoGameBuilder.createLottoGame();
        Map<Rank, Integer> result = getResult(lottoGame, lottoWallet);
        calculateRevenue(result, money);
    }

    private int insertMoney(){
        outputView.printInsertMoney();
        return inputView.insertMoney();
    }

    private LottoWallet buyLotto(int price){
        LottoWallet lottoWallet = new LottoWallet(price);
        outputView.printMyLottery(lottoWallet.getMyLottery());
        return lottoWallet;
    }

    private Map<Rank, Integer> getResult(LottoGame lottoGame, LottoWallet lottoWallet){
        Map<Rank, Integer> result = lottoGame.getRank(lottoWallet);
        outputView.printMyRank(result);
        return result;
    }

    private void calculateRevenue(Map<Rank, Integer> result, int money){
        LottoCalculator lottoCalculator = new LottoCalculator(result, money);
        String revenue = lottoCalculator.calculate();
        outputView.printRevenue(revenue);
    }

}
